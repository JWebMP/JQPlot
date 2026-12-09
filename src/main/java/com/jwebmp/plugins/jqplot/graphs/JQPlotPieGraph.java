package com.jwebmp.plugins.jqplot.graphs;

import com.jwebmp.core.plugins.ComponentInformation;
import com.jwebmp.plugins.jqplot.JQPlotGraph;
import com.jwebmp.plugins.jqplot.graphs.display.JQPlotPieSlice;
import com.jwebmp.plugins.jqplot.options.JQPlotOptions;
import com.jwebmp.plugins.jqplot.options.series.JQPlotSeriesPieOptions;

import java.util.ArrayList;
import java.util.List;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * The line graph implementation
 *
 * @param <J>
 *
 * @author mmagon
 * @since 2014/07/08
 */
@ComponentInformation(
        name = "Pie Graph",
        description = "A pie graph",
        url = "http://www.jqplot.com/examples/pieTest.php")
public class JQPlotPieGraph<J extends JQPlotPieGraph<J>> extends JQPlotGraph<JQPlotOptions<?>, J> {

    private List<JQPlotPieSlice> plotSlices;

    public JQPlotPieGraph() {
        getOptions().getSeriesDefaults().setRendererOptions(new JQPlotSeriesPieOptions<>(this));
    }

    /**
     * Each line should consist of data-points in the form of x,y,x,y,x,y,x,y
     * <p>
     */
    public List<JQPlotPieSlice> addSlices(double[] values) {
        ArrayList<JQPlotPieSlice> output = new ArrayList<>();
        String s = "Slice ";
        for (int i = 0; i < values.length; i++) {
            double value = values[i];
            JQPlotPieSlice slice = new JQPlotPieSlice(s + i + 1, value);
            getPlotSlices().add(slice);
        }

        return output;
    }

    /**
     * Returns the plot lines on this graph
     *
     * @return
     */
    public List<JQPlotPieSlice> getPlotSlices() {
        if (plotSlices == null) {
            plotSlices = new ArrayList<>();
        }
        return plotSlices;
    }

    /**
     * Each line should consist of data-points in the form of x,y,x,y,x,y,x,y
     * <p>
     */
    public JQPlotPieSlice addSlice(String name, double values) {
        JQPlotPieSlice slice = new JQPlotPieSlice(name, values);
        getPlotSlices().add(slice);
        return slice;
    }

    /**
     * 3 Bracket start
     *
     * @return
     */
    @Override
    public StringBuilder getDataPointRender() {
        StringBuilder sb = new StringBuilder();
        sb.append("[[");
        for (JQPlotPieSlice plotLine : getPlotSlices()) {
            sb.append(plotLine).append(STRING_COMMNA);
        }
        if (!getPlotSlices().isEmpty()) {
            // the feature renders once when the graph is constructed, before any slice exists
            sb.deleteCharAt(sb.lastIndexOf(STRING_COMMNA));
        }
        sb.append("]]");
        return sb;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }
}
