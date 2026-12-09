import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

test('date axis chart renders real date tick labels in Chrome', async () => {
  const f = await openFixture(dir, 'jqplot-date-axis');
  try {
    assertCleanLoad(f);
    await f.page.waitForSelector('#dates .jqplot-xaxis-tick');
    const ticks = await f.page.locator('#dates .jqplot-xaxis-tick').allTextContents();
    assert.ok(ticks.length >= 2, 'expected several x ticks, got ' + JSON.stringify(ticks));
    for (const t of ticks) assert.match(t, /^(Dec|Jan|Feb|Mar|Apr) \d{1,2}$/, 'tick should use the %b %#d date format: ' + t);
    assert.ok(ticks.some((t) => /^(Jan|Feb|Mar) /.test(t)), 'a tick inside the data range expected: ' + JSON.stringify(ticks));
    // the data really plotted: three points on the single series
    const points = await f.page.evaluate(() => window.jw.jqplots.dates.series[0].data.length);
    assert.equal(points, 3);
    // the canvas is painted (not an empty chart)
    const painted = await f.page.evaluate(() => {
      const c = document.querySelector('#dates canvas.jqplot-series-canvas');
      return c.getContext('2d').getImageData(0, 0, c.width, c.height).data.some((v, i) => i % 4 === 3 && v);
    });
    assert.ok(painted, 'series canvas is blank');
  } finally { await f.close(); }
});

test('without the date axis renderer script the chart fails loudly (regression guard)', async () => {
  const f = await openFixture(dir, 'jqplot-date-axis', {
    extraRoutes: { '/node_modules/updated-jqplot/dist/plugins/jqplot.dateAxisRenderer.js': (req, res) => { res.writeHead(404); res.end('gone'); return true; } },
  });
  try {
    assert.ok(f.pageErrors.length > 0 || f.consoleErrors.length > 0, 'a missing renderer must surface as a page error');
    assert.equal(await f.page.locator('#dates .jqplot-xaxis-tick').count(), 0, 'no ticks may be drawn without the renderer');
  } finally { await f.close(); }
});

test('resizing the window replots the chart without an error', async () => {
  const f = await openFixture(dir, 'jqplot-date-axis');
  try {
    assertCleanLoad(f);
    await f.page.waitForSelector('#dates .jqplot-xaxis-tick');
    await f.page.evaluate(() => { window.__replots = 0; const p = window.jw.jqplots.dates; const r = p.replot.bind(p); p.replot = (...a) => { window.__replots++; return r(...a); }; });
    await f.page.setViewportSize({ width: 700, height: 500 });
    await f.page.evaluate(() => window.dispatchEvent(new Event('resize')));
    await f.page.waitForFunction(() => window.__replots >= 1, undefined, { timeout: 2000 });
    assert.deepEqual(f.pageErrors, [], 'resize must not throw');
    assert.ok(await f.page.locator('#dates .jqplot-xaxis-tick').count() >= 2, 'the chart must still be drawn after the replot');
  } finally { await f.close(); }
});
