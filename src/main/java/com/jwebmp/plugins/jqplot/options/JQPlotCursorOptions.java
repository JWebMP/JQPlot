package com.jwebmp.plugins.jqplot.options;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.jwebmp.core.generics.XYObject;
import com.jwebmp.core.htmlbuilder.css.displays.Cursors;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.jqplot.JQPlotGraph;
import com.jwebmp.plugins.jqplot.parts.interfaces.JQPlotRendererDefault;

import java.util.ArrayList;
import java.util.List;

/**
 * The Cursor Plugin for the JQuery Plot Library
 *
 * @author mmagon
 * @since 2014/07/09
 */
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.annotation.JsonInclude(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)
public class JQPlotCursorOptions<J extends JQPlotCursorOptions<J>> extends JavaScriptPart<J>
        implements JQPlotRendererDefault {

    /**
     * CSS spec for cursor style
     */
    private Cursors style;
    /**
     * Whether to show the cursor or not.
     */
    private Boolean show;
    /**
     * Show tooltip or not
     */
    private Boolean showTooltip;
    /**
     * Tooltip follows the mouse, it is not at a fixed location.
     */
    private Boolean followMouse;
    /**
     * Where to position tooltip.
     */
    private String tooltipLocation;
    /**
     * Pixel offset of tooltip from the grid boudaries or cursor center.
     */
    private Integer tooltipOffset;
    /**
     * show the grid pixel coordinates of the mouse.
     */
    private Boolean showTooltipGridPosition;
    /**
     * show the unit (data) coordinates of the mouse.
     */
    private Boolean showTooltipUnitPosition;
    /**
     * Used with showVerticalLine to show intersecting data points in the tooltip.
     */
    private Boolean showTooltipDataPosition;
    /**
     * sprintf format string for the tooltip.
     */
    private String tooltipFormatString;
    /**
     * Use the x and y axes formatters to format the text in the tooltip.
     */
    private Boolean useAxesFormatters;

    /**
     * Show position for the specified axes<p>
     * This is an array like [[‘xaxis’, ‘yaxis’], [‘xaxis’, ‘y2axis’]] Default is to compute automatically for all visible axes.
     */
    private List<XYObject> tooltipAxisGroups;
    /**
     * Enable plot zooming.
     */
    private Boolean zoom;
    /**
     * Will expand zoom range to provide more rounded tick values.
     */
    private Boolean looseZoom;
    /**
     * Will reset plot zoom if single click on plot without drag.
     */
    private Boolean clickReset;
    /**
     * Will reset plot zoom if double click on plot without drag.
     */
    private Boolean dblClickReset;
    /**
     * draw a vertical line across the plot which follows the cursor.
     */
    private Boolean showVerticalLine;
    /**
     * draw a horizontal line across the plot which follows the cursor.
     */
    private Boolean showHorizontalLine;
    /**
     * ‘none’, ‘x’ or ‘y’
     */
    private String constrainZoomTo;
    /**
     * pixel distance from data point or marker to consider cursor lines intersecting with point.
     */
    private Integer intersectionThreshold;
    /**
     * Replace the plot legend with an enhanced legend displaying intersection information.
     */
    private Boolean showCursorLegend;
    /**
     * Format string used in the cursor legend.
     */
    private String cursorLegendFormatString;
    /**
     * True to limit actual zoom area to edges of grid, even when zooming outside of plot area.
     */
    private Boolean constrainOutsideZoom;
    /**
     * True will keep updating the tooltip when zooming of the grid.
     */
    private Boolean showTooltipOutsideZoom;

    @JsonIgnore
    private JQPlotGraph linkedGraph;

    /**
     * Constructs a new instance of the cursor object
     *
     * @param linkedGraph
     */
    public JQPlotCursorOptions(JQPlotGraph linkedGraph) {
        this.linkedGraph = linkedGraph;
    }

    /**
     * Gets the linked graph
     *
     * @return
     */
    public JQPlotGraph getLinkedGraph() {
        return linkedGraph;
    }

    /**
     * Set the linked graph and adds the reference
     *
     * @param linkedGraph
     */
    @SuppressWarnings("unchecked")
    public J setLinkedGraph(JQPlotGraph linkedGraph) {
        this.linkedGraph = linkedGraph;
        return (J) this;
    }

    /**
     * CSS spec for cursor style
     *
     * @return
     */
    public Cursors getStyle() {
        return style;
    }

    /**
     * CSS spec for cursor style
     *
     * @param style
     */
    @SuppressWarnings("unchecked")
    public J setStyle(Cursors style) {
        this.style = style;
        return (J) this;
    }

    /**
     * Whether to show the cursor or not.
     *
     * @return
     */
    public Boolean isShow() {
        return show;
    }

    /**
     * Whether to show the cursor or not.
     *
     * @param show
     */
    @SuppressWarnings("unchecked")
    public J setShow(Boolean show) {
        this.show = show;
        return (J) this;
    }

    /**
     * Show tooltip or not
     *
     * @return
     */
    public Boolean isShowTooltip() {
        return showTooltip;
    }

    /**
     * Show tooltip or not
     *
     * @param showTooltip
     */
    @SuppressWarnings("unchecked")
    public J setShowTooltip(Boolean showTooltip) {
        this.showTooltip = showTooltip;
        return (J) this;
    }

    /**
     * Tooltip follows the mouse, it is not at a fixed location.
     *
     * @return
     */
    public Boolean isFollowMouse() {
        return followMouse;
    }

    /**
     * Tooltip follows the mouse, it is not at a fixed location.
     *
     * @param followMouse
     */
    @SuppressWarnings("unchecked")
    public J setFollowMouse(Boolean followMouse) {
        this.followMouse = followMouse;
        return (J) this;
    }

    /**
     * Where to position tooltip. 'n' etc
     *
     * @return
     */
    public String getTooltipLocation() {
        return tooltipLocation;
    }

    /**
     * Where to position tooltip.
     *
     * @param tooltipLocation
     */
    @SuppressWarnings("unchecked")
    public J setTooltipLocation(String tooltipLocation) {
        this.tooltipLocation = tooltipLocation;
        return (J) this;
    }

    /**
     * Pixel offset of tooltip from the grid boundaries or cursor center.
     * <p>
     *
     * @return
     */
    public Integer getTooltipOffset() {
        return tooltipOffset;
    }

    /**
     * Pixel offset of tooltip from the grid boundaries or cursor center.
     * <p>
     *
     * @param tooltipOffset
     */
    @SuppressWarnings("unchecked")
    public J setTooltipOffset(Integer tooltipOffset) {
        this.tooltipOffset = tooltipOffset;
        return (J) this;
    }

    /**
     * show the grid pixel coordinates of the mouse.
     * <p>
     *
     * @return
     */
    public Boolean isShowTooltipGridPosition() {
        return showTooltipGridPosition;
    }

    /**
     * show the grid pixel coordinates of the mouse.
     * <p>
     *
     * @param showTooltipGridPosition
     */
    @SuppressWarnings("unchecked")
    public J setShowTooltipGridPosition(Boolean showTooltipGridPosition) {
        this.showTooltipGridPosition = showTooltipGridPosition;
        return (J) this;
    }

    /**
     * show the unit (data) coordinates of the mouse.
     * <p>
     *
     * @return
     */
    public Boolean isShowTooltipUnitPosition() {
        return showTooltipUnitPosition;
    }

    /**
     * show the unit (data) coordinates of the mouse.
     * <p>
     *
     * @param showTooltipUnitPosition
     */
    @SuppressWarnings("unchecked")
    public J setShowTooltipUnitPosition(Boolean showTooltipUnitPosition) {
        this.showTooltipUnitPosition = showTooltipUnitPosition;
        return (J) this;
    }

    /**
     * Used with showVerticalLine to show intersecting data points in the tooltip.
     * <p>
     *
     * @return
     */
    public Boolean isShowTooltipDataPosition() {
        return showTooltipDataPosition;
    }

    /**
     * Used with showVerticalLine to show intersecting data points in the tooltip.
     * <p>
     *
     * @param showTooltipDataPosition
     */
    @SuppressWarnings("unchecked")
    public J setShowTooltipDataPosition(Boolean showTooltipDataPosition) {
        this.showTooltipDataPosition = showTooltipDataPosition;
        return (J) this;
    }

    /**
     * sprintf format string for the tooltip.
     * <p>
     *
     * @return
     */
    public String getTooltipFormatString() {
        return tooltipFormatString;
    }

    /**
     * sprintf format string for the tooltip.
     * <p>
     *
     * @param tooltipFormatString
     */
    @SuppressWarnings("unchecked")
    public J setTooltipFormatString(String tooltipFormatString) {
        this.tooltipFormatString = tooltipFormatString;
        return (J) this;
    }

    /**
     * Use the x and y axes formatters to format the text in the tooltip.
     * <p>
     *
     * @return
     */
    public Boolean getUseAxesFormatters() {
        return useAxesFormatters;
    }

    /**
     * Use the x and y axes formatters to format the text in the tooltip.
     * <p>
     *
     * @param useAxesFormatters
     */
    @SuppressWarnings("unchecked")
    public J setUseAxesFormatters(Boolean useAxesFormatters) {
        this.useAxesFormatters = useAxesFormatters;
        return (J) this;
    }

    /**
     * Enable plot zooming.
     * <p>
     *
     * @return
     */
    public Boolean isZoom() {
        return zoom;
    }

    /**
     * Enable plot zooming.
     * <p>
     *
     * @param zoom
     */
    @SuppressWarnings("unchecked")
    public J setZoom(Boolean zoom) {
        this.zoom = zoom;
        return (J) this;
    }

    /**
     * Will expand zoom range to provide more rounded tick values.
     * <p>
     *
     * @return
     */
    public Boolean isLooseZoom() {
        return looseZoom;
    }

    /**
     * Will expand zoom range to provide more rounded tick values.
     * <p>
     *
     * @param looseZoom
     */
    @SuppressWarnings("unchecked")
    public J setLooseZoom(Boolean looseZoom) {
        this.looseZoom = looseZoom;
        return (J) this;
    }

    /**
     * Will reset plot zoom if single click on plot without drag.
     * <p>
     *
     * @return
     */
    public Boolean isClickReset() {
        return clickReset;
    }

    /**
     * Will reset plot zoom if single click on plot without drag.
     * <p>
     *
     * @param clickReset
     */
    @SuppressWarnings("unchecked")
    public J setClickReset(Boolean clickReset) {
        this.clickReset = clickReset;
        return (J) this;
    }

    /**
     * Will reset plot zoom if double click on plot without drag.
     * <p>
     *
     * @return
     */
    public Boolean isDblClickReset() {
        return dblClickReset;
    }

    /**
     * Will reset plot zoom if double click on plot without drag.
     * <p>
     *
     * @param dblClickReset
     */
    @SuppressWarnings("unchecked")
    public J setDblClickReset(Boolean dblClickReset) {
        this.dblClickReset = dblClickReset;
        return (J) this;
    }

    /**
     * draw a vertical line across the plot which follows the cursor.
     * <p>
     *
     * @return
     */
    public Boolean isShowVerticalLine() {
        return showVerticalLine;
    }

    /**
     * draw a vertical line across the plot which follows the cursor.
     * <p>
     *
     * @param showVerticalLine
     */
    @SuppressWarnings("unchecked")
    public J setShowVerticalLine(Boolean showVerticalLine) {
        this.showVerticalLine = showVerticalLine;
        return (J) this;
    }

    /**
     * draw a horizontal line across the plot which follows the cursor.
     * <p>
     *
     * @return
     */
    public Boolean isShowHorizontalLine() {
        return showHorizontalLine;
    }

    /**
     * draw a horizontal line across the plot which follows the cursor.
     * <p>
     *
     * @param showHorizontalLine
     */
    @SuppressWarnings("unchecked")
    public J setShowHorizontalLine(Boolean showHorizontalLine) {
        this.showHorizontalLine = showHorizontalLine;
        return (J) this;
    }

    /**
     * ‘none’, ‘x’ or ‘y’
     * <p>
     *
     * @return
     */
    public String getConstrainZoomTo() {
        return constrainZoomTo;
    }

    /**
     * ‘none’, ‘x’ or ‘y’
     * <p>
     *
     * @param constrainZoomTo
     */
    @SuppressWarnings("unchecked")
    public J setConstrainZoomTo(String constrainZoomTo) {
        this.constrainZoomTo = constrainZoomTo;
        return (J) this;
    }

    /**
     * pixel distance from data point or marker to consider cursor lines intersecting with point.
     * <p>
     *
     * @return
     */
    public Integer getIntersectionThreshold() {
        return intersectionThreshold;
    }

    /**
     * pixel distance from data point or marker to consider cursor lines intersecting with point.
     * <p>
     *
     * @param intersectionThreshold
     */
    @SuppressWarnings("unchecked")
    public J setIntersectionThreshold(Integer intersectionThreshold) {
        this.intersectionThreshold = intersectionThreshold;
        return (J) this;
    }

    /**
     * Replace the plot legend with an enhanced legend displaying intersection information.
     * <p>
     *
     * @return
     */
    public Boolean isShowCursorLegend() {
        return showCursorLegend;
    }

    /**
     * Replace the plot legend with an enhanced legend displaying intersection information.
     * <p>
     *
     * @param showCursorLegend
     */
    @SuppressWarnings("unchecked")
    public J setShowCursorLegend(Boolean showCursorLegend) {
        this.showCursorLegend = showCursorLegend;
        return (J) this;
    }

    /**
     * Format string used in the cursor legend.
     * <p>
     *
     * @return
     */
    public String getCursorLegendFormatString() {
        return cursorLegendFormatString;
    }

    /**
     * Format string used in the cursor legend.
     * <p>
     *
     * @param cursorLegendFormatString
     */
    @SuppressWarnings("unchecked")
    public J setCursorLegendFormatString(String cursorLegendFormatString) {
        this.cursorLegendFormatString = cursorLegendFormatString;
        return (J) this;
    }

    /**
     * True to limit actual zoom area to edges of grid, even when zooming outside of plot area.
     * <p>
     *
     * @return
     */
    public Boolean isConstrainOutsideZoom() {
        return constrainOutsideZoom;
    }

    /**
     * True to limit actual zoom area to edges of grid, even when zooming outside of plot area.
     * <p>
     *
     * @param constrainOutsideZoom
     */
    @SuppressWarnings("unchecked")
    public J setConstrainOutsideZoom(Boolean constrainOutsideZoom) {
        this.constrainOutsideZoom = constrainOutsideZoom;
        return (J) this;
    }

    /**
     * True will keep updating the tooltip when zooming of the grid.
     * <p>
     *
     * @return
     */
    public Boolean isShowTooltipOutsideZoom() {
        return showTooltipOutsideZoom;
    }

    /**
     * True will keep updating the tooltip when zooming of the grid.
     * <p>
     *
     * @param showTooltipOutsideZoom
     */
    @SuppressWarnings("unchecked")
    public J setShowTooltipOutsideZoom(Boolean showTooltipOutsideZoom) {
        this.showTooltipOutsideZoom = showTooltipOutsideZoom;
        return (J) this;
    }

    @Override
    public String getRenderer() {
        return "$.jqplot.Cursor";
    }

    /**
     * Show position for the specified axes<p>
     * This is an array like [[‘xaxis’, ‘yaxis’], [‘xaxis’, ‘y2axis’]] Default is to compute automatically for all visible axes.
     *
     * @return
     */
    public List<XYObject> getTooltipAxisGroups() {
        if (tooltipAxisGroups == null) {
            tooltipAxisGroups = new ArrayList<>();
        }
        return tooltipAxisGroups;
    }

    /**
     * Show position for the specified axes<p>
     * This is an array like [[‘xaxis’, ‘yaxis’], [‘xaxis’, ‘y2axis’]] Default is to compute automatically for all visible axes.
     *
     * @param tooltipAxisGroups
     */
    @SuppressWarnings("unchecked")
    public J setTooltipAxisGroups(List<XYObject> tooltipAxisGroups) {
        this.tooltipAxisGroups = tooltipAxisGroups;
        return (J) this;
    }
}
