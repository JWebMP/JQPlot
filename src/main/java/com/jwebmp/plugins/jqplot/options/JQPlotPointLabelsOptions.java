package com.jwebmp.plugins.jqplot.options;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jwebmp.core.generics.CompassPoints;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.jqplot.JQPlotGraph;

import java.util.ArrayList;
import java.util.List;

/**
 * The Point Labels
 *
 * @author GedMarc
 * @since 27 Feb 2016
 */
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.annotation.JsonInclude(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)
public class JQPlotPointLabelsOptions<J extends JQPlotPointLabelsOptions<J>> extends JavaScriptPart<J> {

    /**
     * show the labels or not.
     */
    private Boolean show;

    /**
     * compass location where to position the label around the point.
     */
    private CompassPoints location;
    /**
     * true to use labels within data point arrays.
     */
    private Boolean labelsFromSeries;
    /**
     * array index for location of labels within data point arrays.
     */
    private List<String> seriesLabelIndex;
    /**
     * array of arrays of labels, one array for each series.
     */
    private List<String> labels;
    /**
     * true to display value as stacked in a stacked plot.
     */
    private Boolean stackedValue;
    /**
     * vertical padding in pixels between point and label
     */
    private Integer ypadding;
    /**
     * horizontal padding in pixels between point and label
     */
    private Integer xpadding;
    /**
     * true to escape html entities in the labels.
     */
    private Boolean escapeHTML; //
    /**
     * Number of pixels that the label must be away from an axis boundary in order to be drawn.
     */
    private Integer edgeTolerance; //
    /**
     * A class of a formatter for the tick text.
     */
    private String formatter;
    /**
     * string passed to the formatter.
     */
    private String formatString; //
    /**
     * true to not show a label for a value which is 0.
     */
    private Boolean hideZeros;

    @JsonIgnore
    private JQPlotGraph linkedGraph;

    /**
     * Constructs a new point labels option
     *
     * @param linkedGraph
     */
    public JQPlotPointLabelsOptions(JQPlotGraph linkedGraph) {
        this.linkedGraph = linkedGraph;
    }

    /**
     * Gets whether or not to show the point labels
     *
     * @return
     */
    public Boolean getShow() {
        return show;
    }

    /**
     * Sets whether or not to show point labels
     *
     * @param show
     */
    @SuppressWarnings("unchecked")
    public J setShow(Boolean show) {
        this.show = show;
        return (J) this;
    }

    /**
     * compass location where to position the label around the point.
     *
     * @return
     */
    public CompassPoints getLocation() {
        return location;
    }

    /**
     * compass location where to position the label around the point.
     *
     * @param location
     */
    @SuppressWarnings("unchecked")
    public J setLocation(CompassPoints location) {
        this.location = location;
        return (J) this;
    }

    /**
     * true to use labels within data point arrays.
     *
     * @return
     */
    public Boolean getLabelsFromSeries() {
        return labelsFromSeries;
    }

    /**
     * true to use labels within data point arrays.
     *
     * @param labelsFromSeries
     */
    @SuppressWarnings("unchecked")
    public J setLabelsFromSeries(Boolean labelsFromSeries) {
        this.labelsFromSeries = labelsFromSeries;
        return (J) this;
    }

    /**
     * array index for location of labels within data point arrays.
     *
     * @return
     */
    public List getSeriesLabelIndex() {
        return seriesLabelIndex;
    }

    /**
     * array index for location of labels within data point arrays.
     *
     * @param seriesLabelIndex
     */
    @SuppressWarnings("unchecked")
    public J setSeriesLabelIndex(List seriesLabelIndex) {
        this.seriesLabelIndex = seriesLabelIndex;
        return (J) this;
    }

    /**
     * *
     * array of arrays of labels, one array for each series.
     *
     * @return
     */
    public List<String> getLabels() {

        if (labels == null) {
            labels = new ArrayList<>();
        }
        return labels;
    }

    /**
     * array of arrays of labels, one array for each series.
     *
     * @param labels
     */
    @SuppressWarnings("unchecked")
    public J setLabels(List<String> labels) {
        this.labels = labels;
        return (J) this;
    }

    /**
     * true to display value as stacked in a stacked plot.
     *
     * @return
     */
    public Boolean getStackedValue() {
        return stackedValue;
    }

    /**
     * true to display value as stacked in a stacked plot.
     *
     * @param stackedValue
     */
    @SuppressWarnings("unchecked")
    public J setStackedValue(Boolean stackedValue) {
        this.stackedValue = stackedValue;
        return (J) this;
    }

    /**
     * vertical padding in pixels between point and label
     *
     * @return
     */
    public Integer getYpadding() {
        return ypadding;
    }

    /**
     * vertical padding in pixels between point and label
     *
     * @param ypadding
     */
    @SuppressWarnings("unchecked")
    public J setYpadding(Integer ypadding) {
        this.ypadding = ypadding;
        return (J) this;
    }

    /**
     * horizontal padding in pixels between point and label
     *
     * @return
     */
    public Integer getXpadding() {
        return xpadding;
    }

    /**
     * horizontal padding in pixels between point and label
     *
     * @param xpadding
     */
    @SuppressWarnings("unchecked")
    public J setXpadding(Integer xpadding) {
        this.xpadding = xpadding;
        return (J) this;
    }

    /**
     * true to escape html entities in the labels.
     *
     * @return
     */
    public Boolean getEscapeHTML() {
        return escapeHTML;
    }

    /**
     * true to escape html entities in the labels.
     *
     * @param escapeHTML
     */
    @SuppressWarnings("unchecked")
    public J setEscapeHTML(Boolean escapeHTML) {
        this.escapeHTML = escapeHTML;
        return (J) this;
    }

    /**
     * Number of pixels that the label must be away from an axis boundary in order to be drawn.
     *
     * @return
     */
    public Integer getEdgeTolerance() {
        return edgeTolerance;
    }

    /**
     * Number of pixels that the label must be away from an axis boundary in order to be drawn.
     *
     * @param edgeTolerance
     */
    @SuppressWarnings("unchecked")
    public J setEdgeTolerance(Integer edgeTolerance) {
        this.edgeTolerance = edgeTolerance;
        return (J) this;
    }

    /**
     * A class of a formatter for the tick text. sprintf by default.
     *
     * @return
     */
    public String getFormatter() {
        return formatter;
    }

    /**
     * A class of a formatter for the tick text. sprintf by default.
     *
     * @param formatter
     */
    @SuppressWarnings("unchecked")
    public J setFormatter(String formatter) {
        this.formatter = formatter;
        return (J) this;
    }

    /**
     * string passed to the formatter.
     *
     * @return
     */
    public String getFormatString() {
        return formatString;
    }

    /**
     * string passed to the formatter.
     *
     * @param formatString
     */
    @SuppressWarnings("unchecked")
    public J setFormatString(String formatString) {
        this.formatString = formatString;
        return (J) this;
    }

    /**
     * Whether or not to hide zeros
     *
     * @return
     */
    public Boolean getHideZeros() {
        return hideZeros;
    }

    /**
     * Whether or not to hide zeros
     *
     * @param hideZeros
     */
    @SuppressWarnings("unchecked")
    public J setHideZeros(Boolean hideZeros) {
        this.hideZeros = hideZeros;
        return (J) this;
    }

    /**
     * gets the linked graph
     *
     * @return
     */
    public JQPlotGraph getLinkedGraph() {
        return linkedGraph;
    }

    /*
     * Sets the linked graph
     */
    @SuppressWarnings("unchecked")
    public J setLinkedGraph(JQPlotGraph linkedGraph) {
        this.linkedGraph = linkedGraph;
        return (J) this;
    }
}
