package com.jwebmp.plugins.jqplot.assets;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.plugins.jqplot.JQPlotGraph;
import com.jwebmp.plugins.jqplot.JQPlotPageConfigurator;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Test helpers: the scripts jqPlot registers, which plugin each renderer needs and how a graph is rendered on a page.
 */
final class JQPlotAssets {
    static final String DIST = "node_modules/updated-jqplot/dist/";
    static final String CORE = DIST + "jquery.updated-jqplot.min.js";
    static final String CSS = DIST + "jquery.jqplot.min.css";

    private static final Pattern RENDERER = Pattern.compile("[$][.]jqplot[.]([A-Za-z0-9_]+)");

    /**
     * Renderer or helper name used after {@code $.jqplot.} mapped to the plugin script that defines it. An empty script
     * means that the name is part of the core script.
     */
    static final Map<String, String> PLUGIN_FOR = new LinkedHashMap<>();

    static {
        for (String core : List.of("config", "use_excanvas", "LineRenderer", "LinearAxisRenderer", "AxisTickRenderer",
                "AxisLabelRenderer", "MarkerRenderer", "DivTitleRenderer", "CanvasGridRenderer",
                "TableLegendRenderer")) {
            PLUGIN_FOR.put(core, "");
        }
        PLUGIN_FOR.put("BarRenderer", plugin("barRenderer"));
        PLUGIN_FOR.put("PieRenderer", plugin("pieRenderer"));
        PLUGIN_FOR.put("PieLegendRenderer", plugin("pieRenderer"));
        PLUGIN_FOR.put("DonutRenderer", plugin("donutRenderer"));
        PLUGIN_FOR.put("BubbleRenderer", plugin("bubbleRenderer"));
        PLUGIN_FOR.put("CategoryAxisRenderer", plugin("categoryAxisRenderer"));
        PLUGIN_FOR.put("DateAxisRenderer", plugin("dateAxisRenderer"));
        PLUGIN_FOR.put("CanvasAxisLabelRenderer", plugin("canvasAxisLabelRenderer"));
        PLUGIN_FOR.put("CanvasAxisTickRenderer", plugin("canvasAxisTickRenderer"));
        PLUGIN_FOR.put("EnhancedLegendRenderer", plugin("enhancedLegendRenderer"));
        PLUGIN_FOR.put("EnhancedPieLegendRenderer", plugin("enhancedPieLegendRenderer"));
        PLUGIN_FOR.put("Cursor", plugin("cursor"));
        PLUGIN_FOR.put("Highlighter", plugin("highlighter"));
    }

    private JQPlotAssets() {
    }

    static String plugin(String name) {
        return DIST + "plugins/jqplot." + name + ".js";
    }

    /**
     * The scripts the configurator registers, in the order the Angular asset manager emits them (stable sort on the sort
     * order).
     */
    static List<NgScript> registered() {
        List<NgScript> scripts = new ArrayList<>(Arrays.asList(JQPlotPageConfigurator.class.getAnnotationsByType(NgScript.class)));
        scripts.sort(Comparator.comparingInt(NgScript::sortOrder));
        return scripts;
    }

    static List<String> registeredPaths() {
        return registered().stream().map(NgScript::value).toList();
    }

    /**
     * Every {@code $.jqplot.Name} the given script text uses.
     */
    static Set<String> referencedNames(String script) {
        Set<String> names = new LinkedHashSet<>();
        Matcher matcher = RENDERER.matcher(script);
        while (matcher.find()) {
            names.add(matcher.group(1));
        }
        return names;
    }

    /**
     * The plugin scripts a rendered graph needs, derived from the {@code $.jqplot.} references in its script and from the
     * option keys that switch on a plugin.
     */
    static Set<String> requiredScripts(String script) {
        Set<String> required = new LinkedHashSet<>();
        for (String name : referencedNames(script)) {
            String plugin = PLUGIN_FOR.get(name);
            if (plugin == null) {
                throw new AssertionError("$.jqplot." + name + " is rendered but no plugin script is mapped for it");
            }
            if (!plugin.isEmpty()) {
                required.add(plugin);
            }
        }
        if (script.contains("\"pointLabels\"")) {
            required.add(plugin("pointLabels"));
        }
        if (script.contains("\"highlighter\"")) {
            required.add(plugin("highlighter"));
        }
        if (script.contains("\"cursor\"")) {
            required.add(plugin("cursor"));
        }
        if (script.contains("\"canvasOverlay\"")) {
            required.add(plugin("canvasOverlay"));
        }
        // the canvas axis renderers draw their text with the canvas text renderer
        if (required.contains(plugin("canvasAxisLabelRenderer")) || required.contains(plugin("canvasAxisTickRenderer"))) {
            required.add(plugin("canvasTextRenderer"));
        }
        return required;
    }

    /**
     * Renders the graph on a page and returns the page script, exactly what a browser would run.
     */
    static String renderedScript(JQPlotGraph<?, ?> graph) {
        return page(graph).renderJavascript().toString();
    }

    static Page<?> page(JQPlotGraph<?, ?> graph) {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(graph));
        return page;
    }

    /**
     * A page whose head loads the given scripts in the given order, followed by the page script for the graph.
     */
    static String servedPage(JQPlotGraph<?, ?> graph, List<String> scriptPaths) {
        Page<?> page = page(graph);
        String html = page.toString(true);
        StringBuilder head = new StringBuilder();
        for (String path : scriptPaths) {
            head.append("<script src=\"/").append(path).append("\"></script>\n");
        }
        return html.replace("</head>", head + "</head>")
                .replace("</body>", "<script>" + page.renderJavascript() + "</script></body>");
    }
}
