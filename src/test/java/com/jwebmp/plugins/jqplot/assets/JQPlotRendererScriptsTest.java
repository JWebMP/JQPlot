package com.jwebmp.plugins.jqplot.assets;

import com.jwebmp.core.base.servlets.enumarations.Orientation;
import com.jwebmp.plugins.jqplot.graphs.JQPlotBarGraph;
import com.jwebmp.plugins.jqplot.graphs.JQPlotLineGraph;
import com.jwebmp.plugins.jqplot.graphs.JQPlotPieGraph;
import com.jwebmp.plugins.jqplot.graphs.display.JQPlotBar;
import com.jwebmp.plugins.jqplot.options.axis.JQPlotAxisDateRendererOptions;
import com.jwebmp.plugins.jqplot.options.legends.JQPlotLegendRendererEnhancedOptions;
import com.jwebmp.plugins.jqplot.options.legends.JQPlotLegendRendererOptions;
import com.jwebmp.plugins.jqplot.options.legends.JQPlotLegendRendererPieEnhancedOptions;
import com.jwebmp.plugins.jqplot.options.legends.JQPlotLegendRendererPieOptions;
import com.jwebmp.plugins.jqplot.options.ticks.JQPlotTickOptionsCanvasAxisTick;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.jwebmp.plugins.jqplot.assets.JQPlotAssets.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Renders graphs through a page and checks that every plugin script their script needs is registered, after the core.
 */
@SuppressWarnings({"unchecked", "rawtypes"})
class JQPlotRendererScriptsTest {

    private static void assertRegisteredAfterCore(Set<String> required) {
        List<String> paths = registeredPaths();
        for (String path : required) {
            assertTrue(paths.contains(path), "not registered: " + path);
            assertTrue(paths.indexOf(path) > paths.indexOf(CORE), "must load after the core: " + path);
        }
    }

    @Test
    void dateAxis() {
        JQPlotLineGraph<?> graph = new JQPlotLineGraph<>();
        graph.setID("dates");
        graph.addLine("2024-01-01,1,2024-02-01,3,2024-03-01,2");
        graph.getOptions().getAxes().getxAxis().setRendererOptions(new JQPlotAxisDateRendererOptions(graph));

        String script = renderedScript(graph);
        assertTrue(script.contains("\"renderer\" : $.jqplot.DateAxisRenderer"), script);
        assertTrue(script.contains("$.jqplot('dates',[[['2024-01-01',1]"), script);
        Set<String> required = requiredScripts(script);
        assertEquals(Set.of(plugin("dateAxisRenderer")), required);
        assertRegisteredAfterCore(required);
    }

    @Test
    void categoryAxis() {
        JQPlotLineGraph<?> graph = new JQPlotLineGraph<>();
        graph.addLine("1,2,2,4");
        graph.getOptions().getAxes().getxAxis()
                .setRendererOptions(new com.jwebmp.plugins.jqplot.options.axis.JQPlotAxisLabelRendererOptionsCategoryLabels(graph));

        String script = renderedScript(graph);
        assertTrue(script.contains("\"renderer\" : $.jqplot.CategoryAxisRenderer"), script);
        Set<String> required = requiredScripts(script);
        assertEquals(Set.of(plugin("categoryAxisRenderer")), required);
        assertRegisteredAfterCore(required);
    }

    @Test
    void barRendererWithCategoryAxis() {
        JQPlotBarGraph<?> graph = new JQPlotBarGraph<>(Orientation.VERTICAL);
        graph.addBar(new JQPlotBar("Cat 1", 12.0));
        graph.addBar(new JQPlotBar("Cat 2", 14.0));

        String script = renderedScript(graph);
        assertTrue(script.contains("$.jqplot.BarRenderer"), script);
        assertTrue(script.contains("$.jqplot.CategoryAxisRenderer"), script);
        Set<String> required = requiredScripts(script);
        assertTrue(required.contains(plugin("barRenderer")), required.toString());
        assertTrue(required.contains(plugin("categoryAxisRenderer")), required.toString());
        assertRegisteredAfterCore(required);
    }

    @Test
    void pieRenderer() {
        JQPlotPieGraph<?> graph = new JQPlotPieGraph<>();
        graph.addSlice("A", 4);
        graph.addSlice("B", 6);

        String script = renderedScript(graph);
        assertTrue(script.contains("\"renderer\" : $.jqplot.PieRenderer"), script);
        Set<String> required = requiredScripts(script);
        assertEquals(Set.of(plugin("pieRenderer")), required);
        assertRegisteredAfterCore(required);
    }

    @Test
    void enhancedLegend() {
        JQPlotLineGraph<?> graph = new JQPlotLineGraph<>();
        graph.addLine("1,2,2,4");
        graph.getOptions().getLegendOptions().setShow(true);
        // the legend renderer defaults to the enhanced legend renderer
        assertInstanceOf(JQPlotLegendRendererEnhancedOptions.class, graph.getOptions().getLegendOptions().getRendererOptions());

        String script = renderedScript(graph);
        assertTrue(script.contains("\"renderer\" : $.jqplot.EnhancedLegendRenderer"), script);
        Set<String> required = requiredScripts(script);
        assertEquals(Set.of(plugin("enhancedLegendRenderer")), required);
        assertRegisteredAfterCore(required);
    }

    @Test
    void enhancedPieLegend() {
        JQPlotPieGraph<?> graph = new JQPlotPieGraph<>();
        graph.addSlice("A", 4);
        graph.getOptions().getLegendOptions().setShow(true);
        graph.getOptions().getLegendOptions().setRendererOptions(new JQPlotLegendRendererPieEnhancedOptions(graph));

        String script = renderedScript(graph);
        assertTrue(script.contains("$.jqplot.EnhancedPieLegendRenderer"), script);
        Set<String> required = requiredScripts(script);
        assertTrue(required.contains(plugin("enhancedPieLegendRenderer")), required.toString());
        assertRegisteredAfterCore(required);
    }

    @Test
    void canvasAxisTickRendererPullsInTheCanvasTextRendererBeforeIt() {
        JQPlotLineGraph<?> graph = new JQPlotLineGraph<>();
        graph.addLine("1,2,2,4");
        graph.getOptions().getAxes().getxAxis().setTickRendererOptions(new JQPlotTickOptionsCanvasAxisTick(graph));

        String script = renderedScript(graph);
        assertTrue(script.contains("$.jqplot.CanvasAxisTickRenderer"), script);
        Set<String> required = requiredScripts(script);
        assertEquals(Set.of(plugin("canvasAxisTickRenderer"), plugin("canvasTextRenderer")), required);
        assertRegisteredAfterCore(required);
        List<String> paths = registeredPaths();
        assertTrue(paths.indexOf(plugin("canvasTextRenderer")) < paths.indexOf(plugin("canvasAxisTickRenderer")));
    }

    @Test
    void highlighterAndPointLabelsAreRegistered() {
        JQPlotBarGraph<?> graph = new JQPlotBarGraph<>(Orientation.VERTICAL);
        graph.addBar(new JQPlotBar("Cat 1", 12.0));
        graph.getOptions().getSeriesDefaults().getPointLabels().setShow(Boolean.TRUE);
        graph.getOptions().getHighlighter().setShow(true);

        String script = renderedScript(graph);
        Set<String> required = requiredScripts(script);
        assertTrue(required.contains(plugin("pointLabels")), script);
        assertTrue(required.contains(plugin("highlighter")), script);
        assertRegisteredAfterCore(required);
    }

    @Test
    void theLegendRenderersNameLegendRenderers() {
        // these used to name the date axis and pie series renderers
        assertEquals("$.jqplot.TableLegendRenderer", new JQPlotLegendRendererOptions<>(new JQPlotLineGraph<>()).getRenderer());
        assertEquals("$.jqplot.PieLegendRenderer", new JQPlotLegendRendererPieOptions<>(new JQPlotPieGraph<>()).getRenderer());
    }

    @Test
    void aPlainLineChartNeedsNothingBeyondTheCore() {
        JQPlotLineGraph<?> graph = new JQPlotLineGraph<>();
        graph.addLine("1,2,2,4,3,3");
        graph.getOptions().getTitle().setText("Plain");

        String script = renderedScript(graph);
        assertTrue(referencedNames(script).stream().allMatch(n -> PLUGIN_FOR.get(n) != null && PLUGIN_FOR.get(n).isEmpty()),
                script);
        assertEquals(Set.of(), requiredScripts(script));
        assertFalse(script.contains("Renderer"), script);
        // everything it uses is in the core script, which is the first and lowest registered script
        assertEquals(CORE, registeredPaths().getFirst());
    }
}
