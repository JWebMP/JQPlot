package com.jwebmp.plugins.jqplot;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;

/**
 * Page configurator for jqPlot — versatile jQuery plotting plugin.
 * <p>
 * The assets come from the npm package {@code updated-jqplot@1.0.9-2} (the build published from the official jqPlot
 * repository, dual-licensed MIT or GPL v2 and used here under MIT). It is pinned exactly because the bare version
 * {@code 1.0.9} of that package sorts after {@code 1.0.9-2} and would be picked by a caret range. The package ships
 * jqPlot core as {@code jquery.updated-jqplot.min.js} ({@code dist/jquery.jqplot.js} is only a source boot loader and
 * is not used) and every renderer/plugin as a separate {@code dist/plugins/jqplot.*.js} file.
 * <p>
 * The Angular build only supports global scripts (the {@code @NgScript} annotations are collected for the whole
 * application), so loading cannot be made per chart. Instead only the plugins that the Java option classes in this
 * module can emit are registered, each with an explicit sort order so the order is deterministic:
 * <ul>
 * <li>100 core, then 110-112 the canvas text renderer before the canvas axis label/tick renderers that use it</li>
 * <li>120 category axis ({@code JQPlotAxisLabelRendererOptionsCategoryLabels}), 121 date axis
 * ({@code JQPlotAxisDateRendererOptions})</li>
 * <li>130 bar, 131 pie (also the pie legend), 132 donut, 133 bubble series renderers</li>
 * <li>140 enhanced legend, 141 enhanced pie legend</li>
 * <li>150 cursor, 151 highlighter, 152 point labels, 153 canvas overlay</li>
 * </ul>
 * jqPlot plugins that have no Java wrapper (trendline, dragable, logAxisRenderer, ohlc, funnel, meterGauge, mekko,
 * pyramid, block, Bezier, highlightingCursor, ciParser, json2, mobile and excanvas) are deliberately not registered, as
 * several of them switch themselves on for every plot once {@code $.jqplot.config.enablePlugins} is true.
 */
@PluginInformation(
        pluginName = "JqPlot",
        pluginUniqueName = "jq-plot",
        pluginDescription =
                "jqPlot is a versatile and expandable jQuery plotting plugin with customizable renderers for lines, bars, pies, bubbles, and more.",
        pluginVersion = "1.0.9",
        pluginDependancyUniqueIDs = "jquery",
        pluginCategories = "jqplot, jquery, graphs, graphing, plotting, charts",
        pluginSubtitle = "A Versatile and Expandable jQuery Plotting Plugin!",
        pluginGitUrl = "https://github.com/JWebMP/JWebMP",
        pluginSourceUrl = "http://www.jqplot.com/",
        pluginWikiUrl = "https://github.com/JWebMP/JWebMP/wiki",
        pluginOriginalHomepage = "http://www.jqplot.com/",
        pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins/jqplot",
        pluginIconUrl = "",
        pluginIconImageUrl = "",
        pluginLastUpdatedDate = "2026/05/09",
        pluginGroupId = "com.jwebmp.plugins",
        pluginArtifactId = "jqplot",
        pluginModuleName = "com.jwebmp.plugins.jqplot",
        pluginStatus = PluginStatus.Released)
@TsDependency(value = "updated-jqplot", version = "1.0.9-2")
@NgScript(value = "node_modules/updated-jqplot/dist/jquery.updated-jqplot.min.js", sortOrder = 100)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.canvasTextRenderer.js", sortOrder = 110)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.canvasAxisLabelRenderer.js", sortOrder = 111)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.canvasAxisTickRenderer.js", sortOrder = 112)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.categoryAxisRenderer.js", sortOrder = 120)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.dateAxisRenderer.js", sortOrder = 121)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.barRenderer.js", sortOrder = 130)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.pieRenderer.js", sortOrder = 131)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.donutRenderer.js", sortOrder = 132)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.bubbleRenderer.js", sortOrder = 133)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.enhancedLegendRenderer.js", sortOrder = 140)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.enhancedPieLegendRenderer.js", sortOrder = 141)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.cursor.js", sortOrder = 150)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.highlighter.js", sortOrder = 151)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.pointLabels.js", sortOrder = 152)
@NgScript(value = "node_modules/updated-jqplot/dist/plugins/jqplot.canvasOverlay.js", sortOrder = 153)
@NgStyleSheet(value = "node_modules/updated-jqplot/dist/jquery.jqplot.min.css", sortOrder = 100)
public class JQPlotPageConfigurator implements IPageConfigurator<JQPlotPageConfigurator> {
    @Override
    public IPage<?> configure(IPage<?> page) {
        return page;
    }

    @Override
    public boolean enabled() {
        return true;
    }
}
