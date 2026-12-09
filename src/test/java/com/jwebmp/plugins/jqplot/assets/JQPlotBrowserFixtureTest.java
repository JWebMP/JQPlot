package com.jwebmp.plugins.jqplot.assets;

import com.guicedee.client.IGuiceContext;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.base.angular.client.services.AnnotationHelper;
import com.jwebmp.plugins.jqplot.JQPlotPageConfigurator;
import com.jwebmp.plugins.jqplot.JQPlotGraph;
import com.jwebmp.plugins.jqplot.graphs.JQPlotLineGraph;
import com.jwebmp.plugins.jqplot.options.axis.JQPlotAxisDateRendererOptions;
import com.jwebmp.plugins.jqplot.options.ticks.JQPlotTickOptionsAxisTick;
import com.jwebmp.testing.BrowserFixture;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Writes the pages the headless-browser specs in {@code src/test/browser} drive in Chrome (run them with
 * {@code node ../../testlib/browser/run.mjs .} after this test). The head carries every global script the Angular asset
 * manager would emit, in its order, and the fixture's npm dependencies are the {@code @TsDependency} packages those scripts
 * come from, at the versions the plugins declare.
 */
class JQPlotBrowserFixtureTest {

    /** The global scripts as the asset manager emits them, across every plugin on the test class path. */
    private static List<String> globalScripts() {
        List<NgScript> all = IGuiceContext.get(AnnotationHelper.class).getGlobalAnnotations(NgScript.class);
        return all.stream()
                .filter(s -> s.value().startsWith("node_modules/"))
                .sorted(Comparator.comparingInt(NgScript::sortOrder))
                .map(NgScript::value)
                .toList();
    }

    /** package name of a node_modules path, including an npm scope. */
    private static String packageOf(String path) {
        String[] parts = path.substring("node_modules/".length()).split("/");
        return parts[0].startsWith("@") ? parts[0] + "/" + parts[1] : parts[0];
    }

    /** The page configurators whose assets the page loads: jqPlot and the jQuery plugin it declares as its dependency. */
    private static List<Class<?>> configurators() {
        try {
            return List.of(Class.forName("com.jwebmp.plugins.jquery.JQueryPageConfigurator"), JQPlotPageConfigurator.class);
        } catch (ClassNotFoundException e) {
            throw new AssertionError("the jquery plugin must be on the class path", e);
        }
    }

    private static Map<String, String> declaredDependencies(List<String> scripts) {
        Map<String, String> versions = new HashMap<>();
        for (Class<?> configurator : configurators()) {
            for (TsDependency d : configurator.getAnnotationsByType(TsDependency.class)) {
                versions.put(d.value(), d.version());
            }
        }
        Map<String, String> needed = new TreeMap<>();
        for (String script : scripts) {
            String pkg = packageOf(script);
            String version = versions.get(pkg);
            assertTrue(version != null, "no @TsDependency declares " + pkg + " which " + script + " is loaded from");
            needed.put(pkg, version);
        }
        return needed;
    }

    private static String page(JQPlotGraph<?, ?> graph, List<String> scripts) {
        return JQPlotAssets.servedPage(graph, scripts);
    }

    @Test
    @DisplayName("Date axis line chart page for the browser")
    void dateAxisFixture() {
        JQPlotLineGraph<?> graph = new JQPlotLineGraph<>();
        graph.setID("dates");
        graph.addLine("2024-01-01,1,2024-02-01,3,2024-03-01,2");
        graph.getOptions().getAxes().getxAxis().setRendererOptions(new JQPlotAxisDateRendererOptions<>(graph));
        ((JQPlotTickOptionsAxisTick<?>) graph.getOptions().getAxes().getxAxis().getTickRendererOptions())
                .setFormatString("%b %#d");
        List<String> scripts = globalScripts();
        assertTrue(scripts.stream().anyMatch(s -> s.endsWith("/jquery/dist/jquery.js")),
                "jQuery must be among the global scripts the asset manager emits: " + scripts);
        String html = page(graph, scripts);
        assertFalse(html.isBlank());
        BrowserFixture.write("jqplot-date-axis", html, declaredDependencies(scripts));
    }
}
