package com.jwebmp.plugins.jqplot.assets;

import com.guicedee.client.IGuiceContext;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.services.AnnotationHelper;
import com.jwebmp.plugins.jqplot.JQPlotGraph;
import com.jwebmp.plugins.jqplot.graphs.JQPlotLineGraph;
import com.jwebmp.plugins.jqplot.options.axis.JQPlotAxisDateRendererOptions;
import com.jwebmp.plugins.jqplot.options.ticks.JQPlotTickOptionsAxisTick;
import com.jwebmp.testing.BaseIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;

import static com.jwebmp.plugins.jqplot.assets.JQPlotAssets.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Serves a page with a date axis chart over HTTP using the shared testlib fixture. The page head lists the scripts in
 * the order the Angular asset manager emits them, taken from the global annotations it reads.
 */
class JQPlotDateAxisIntegrationTest extends BaseIntegrationTest {

    /**
     * The scripts as the asset manager resolves them: every global NgScript, stable sorted by sort order.
     */
    private static List<String> assetManagerScripts() {
        List<NgScript> all = IGuiceContext.get(AnnotationHelper.class).getGlobalAnnotations(NgScript.class);
        return all.stream()
                .filter(s -> s.value().startsWith(DIST))
                .sorted(Comparator.comparingInt(NgScript::sortOrder))
                .map(NgScript::value)
                .toList();
    }

    @Override
    protected String htmlSupplier() {
        JQPlotLineGraph<?> graph = new JQPlotLineGraph<>();
        graph.setID("served");
        graph.addLine("2024-01-01,1,2024-02-01,3,2024-03-01,2");
        graph.getOptions().getAxes().getxAxis().setRendererOptions(new JQPlotAxisDateRendererOptions<>(graph));
        ((JQPlotTickOptionsAxisTick<?>) graph.getOptions().getAxes().getxAxis().getTickRendererOptions())
                .setFormatString("%b %#d");
        return servedPage(graph, assetManagerScripts());
    }

    @Test
    @DisplayName("The asset manager sees the same jqPlot scripts the configurator declares")
    void assetManagerReadsTheDeclaredScripts() {
        assertEquals(registeredPaths(), assetManagerScripts());
    }

    @Test
    @DisplayName("Served date axis chart loads the core, then the date axis renderer, then runs")
    void servedPageLoadsTheDateAxisRenderer() throws Exception {
        runHttpServerSmoke("id=\"served\"");
    }

    @Override
    protected void validateComponentConsistency(String html) {
        super.validateComponentConsistency(html);
        int core = html.indexOf("src=\"/" + CORE + "\"");
        int date = html.indexOf("src=\"/" + plugin("dateAxisRenderer") + "\"");
        int run = html.indexOf("$.jqplot('served'");
        assertTrue(core > 0, html);
        assertTrue(date > core, "the date axis renderer must load after the core\n" + html);
        assertTrue(run > date, "the chart must be created after the scripts\n" + html);
        assertTrue(html.contains("\"renderer\" : $.jqplot.DateAxisRenderer"), html);
        assertTrue(html.contains("\"formatString\" : \"%b %#d\""), html);
        assertTrue(html.contains("[[['2024-01-01',1], ['2024-02-01',3], ['2024-03-01',2]]]"), html);
        assertEquals(1, html.split("src=\"/" + CORE.replace(".", "\\.") + "\"", -1).length - 1);
    }
}
