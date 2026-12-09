package com.jwebmp.plugins.jqplot.assets;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.plugins.jqplot.JQPlotPageConfigurator;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static com.jwebmp.plugins.jqplot.assets.JQPlotAssets.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The scripts and stylesheet jqPlot declares for the Angular build.
 */
class JQPlotAssetsTest {
    /**
     * The files that npm package updated-jqplot 1.0.9-2 ships under dist/plugins (checked against the packed tarball).
     */
    private static final Set<String> SHIPPED_PLUGINS = Set.of(
            "jqplot.BezierCurveRenderer.js", "jqplot.barRenderer.js", "jqplot.blockRenderer.js",
            "jqplot.bubbleRenderer.js", "jqplot.canvasAxisLabelRenderer.js", "jqplot.canvasAxisTickRenderer.js",
            "jqplot.canvasOverlay.js", "jqplot.canvasTextRenderer.js", "jqplot.categoryAxisRenderer.js",
            "jqplot.ciParser.js", "jqplot.cursor.js", "jqplot.dateAxisRenderer.js", "jqplot.donutRenderer.js",
            "jqplot.dragable.js", "jqplot.enhancedLegendRenderer.js", "jqplot.enhancedPieLegendRenderer.js",
            "jqplot.funnelRenderer.js", "jqplot.highlighter.js", "jqplot.highlightingCursor.js", "jqplot.json2.js",
            "jqplot.logAxisRenderer.js", "jqplot.mekkoAxisRenderer.js", "jqplot.mekkoRenderer.js",
            "jqplot.meterGaugeRenderer.js", "jqplot.mobile.js", "jqplot.ohlcRenderer.js", "jqplot.pieRenderer.js",
            "jqplot.pointLabels.js", "jqplot.pyramidAxisRenderer.js", "jqplot.pyramidGridRenderer.js",
            "jqplot.pyramidRenderer.js", "jqplot.trendline.js");

    /**
     * Plugins that have no Java option class; they must not be loaded because several switch themselves on for every plot.
     */
    private static final List<String> UNWRAPPED = List.of("trendline", "dragable", "logAxisRenderer", "ohlcRenderer",
            "funnelRenderer", "meterGaugeRenderer", "mekkoRenderer", "mekkoAxisRenderer", "pyramidRenderer",
            "pyramidAxisRenderer", "pyramidGridRenderer", "blockRenderer", "BezierCurveRenderer", "highlightingCursor",
            "ciParser", "json2", "mobile");

    @Test
    void declaresTheUpdatedJqplotPackageWithAnExactVersion() {
        TsDependency dependency = JQPlotPageConfigurator.class.getAnnotation(TsDependency.class);
        assertNotNull(dependency);
        assertEquals("updated-jqplot", dependency.value());
        // npm also holds a bare 1.0.9 that sorts above 1.0.9-2, so a range could pick another build
        assertEquals("1.0.9-2", dependency.version());
    }

    @Test
    void coreAndStylesheetAreTheFilesThatShipInThePackage() {
        NgStyleSheet css = JQPlotPageConfigurator.class.getAnnotation(NgStyleSheet.class);
        assertEquals(CSS, css.value());
        List<String> paths = registeredPaths();
        // dist/jquery.jqplot.js is only a source boot loader, the core is the updated-jqplot file
        assertEquals(CORE, paths.getFirst());
        assertFalse(paths.contains(DIST + "jquery.jqplot.js"));
        assertFalse(paths.contains(DIST + "jquery.jqplot.min.js"));
    }

    @Test
    void theOldJqplotPackageIsNoLongerReferenced() {
        for (String path : registeredPaths()) {
            assertFalse(path.startsWith("node_modules/jqplot/"), path);
            assertFalse(path.contains("bower"), path);
        }
        assertNotEquals("jqplot", JQPlotPageConfigurator.class.getAnnotation(TsDependency.class).value());
    }

    @Test
    void everyRegisteredPluginIsAFileOfThePackage() {
        for (String path : registeredPaths()) {
            if (path.equals(CORE)) {
                continue;
            }
            assertTrue(path.startsWith(DIST + "plugins/"), path);
            assertTrue(SHIPPED_PLUGINS.contains(path.substring((DIST + "plugins/").length())), path);
        }
    }

    @Test
    void sortOrdersAreExplicitUniqueAndTheCoreComesFirst() {
        List<NgScript> scripts = registered();
        Set<Integer> orders = new HashSet<>();
        for (NgScript script : scripts) {
            assertTrue(orders.add(script.sortOrder()), "duplicate sort order " + script.sortOrder() + " " + script.value());
            assertTrue(script.sortOrder() >= 100, script.value());
        }
        assertEquals(CORE, scripts.getFirst().value());
        assertEquals(100, scripts.getFirst().sortOrder());
        assertTrue(scripts.stream().skip(1).allMatch(s -> s.sortOrder() > 100));
    }

    @Test
    void jqueryIsLoadedBeforeJqplot() {
        // the jquery plugin registers jquery at 1; jqplot must stay behind it
        assertTrue(registered().getFirst().sortOrder() > 1);
    }

    @Test
    void canvasTextRendererPrecedesTheCanvasAxisRenderersThatUseIt() {
        List<String> paths = registeredPaths();
        int text = paths.indexOf(plugin("canvasTextRenderer"));
        assertTrue(text > 0);
        assertTrue(paths.indexOf(plugin("canvasAxisLabelRenderer")) > text);
        assertTrue(paths.indexOf(plugin("canvasAxisTickRenderer")) > text);
    }

    @Test
    void everyPluginComesAfterTheCoreItExtends() {
        List<String> paths = registeredPaths();
        int core = paths.indexOf(CORE);
        for (String path : paths) {
            if (!path.equals(CORE)) {
                assertTrue(paths.indexOf(path) > core, path);
            }
        }
    }

    @Test
    void pluginsWithoutAJavaWrapperAreNotLoaded() {
        List<String> paths = registeredPaths();
        for (String name : UNWRAPPED) {
            assertTrue(paths.stream().noneMatch(p -> p.contains("jqplot." + name + ".")), name);
        }
        assertTrue(paths.stream().noneMatch(p -> p.contains("excanvas")));
        // bundled jQuery copies in the package must never be loaded next to the jquery plugin
        assertTrue(paths.stream().noneMatch(p -> p.endsWith("jquery.js") || p.endsWith("jquery.min.js")));
    }

    @Test
    void everyPluginIsNeededByAJavaOptionClass() {
        Set<String> needed = new HashSet<>(JQPlotAssets.PLUGIN_FOR.values());
        needed.remove("");
        needed.addAll(List.of(plugin("canvasTextRenderer"), plugin("pointLabels"), plugin("canvasOverlay")));
        for (String path : registeredPaths()) {
            if (!path.equals(CORE)) {
                assertTrue(needed.contains(path), path + " is registered but no Java option needs it");
            }
        }
        for (String path : needed) {
            assertTrue(registeredPaths().contains(path), path + " is needed by a Java option but not registered");
        }
    }

    /**
     * Every {@code $.jqplot.} reference in the sources of the option classes must be known, so a new option class cannot
     * be added without deciding which plugin script it needs.
     */
    @Test
    void everyRendererTheOptionClassesEmitHasAKnownScript() throws IOException {
        Path root = Path.of("src", "main", "java", "com", "jwebmp", "plugins", "jqplot");
        Pattern literal = Pattern.compile("\"\\$\\.jqplot\\.([A-Za-z0-9_]+)\"");
        Set<String> found = new TreeSet<>();
        try (Stream<Path> files = Files.walk(root)) {
            for (Path file : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                Matcher matcher = literal.matcher(Files.readString(file));
                while (matcher.find()) {
                    found.add(matcher.group(1));
                }
            }
        }
        assertFalse(found.isEmpty());
        Set<String> unknown = new TreeSet<>(found);
        unknown.removeAll(JQPlotAssets.PLUGIN_FOR.keySet());
        assertTrue(unknown.isEmpty(), "renderers without a mapped script: " + unknown);
        assertTrue(found.containsAll(List.of("DateAxisRenderer", "CategoryAxisRenderer", "BarRenderer", "PieRenderer",
                "EnhancedLegendRenderer", "CanvasAxisLabelRenderer", "CanvasAxisTickRenderer", "DonutRenderer",
                "BubbleRenderer")));
    }
}
