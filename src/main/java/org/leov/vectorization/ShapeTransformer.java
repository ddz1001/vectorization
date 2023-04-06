package org.leov.vectorization;

import org.w3c.dom.Element;

import java.awt.Point;
import java.awt.Color;
import java.util.List;

/**
 * Transform a given shape using information provided in ShapeContext
 */
@FunctionalInterface
public interface ShapeTransformer {
    /**
     * Set the svg points attribute
     * @param element
     * @param points
     */
    static void setPoints(Element element, List<Point> points) {
        element.setAttributeNS(null, "points", VectorizationUtils.pointsToSvgCoordinates(points));
    }

    /**
     * Set the svg fill color as a hex string
     * @param element
     * @param color
     */
    static void setFillColor(Element element, Color color) {
        element.setAttributeNS(null, "fill", VectorizationUtils.colorToSvgHex(color));
    }

    /**
     * Set required elements, points and fill attributes
     * @param details
     * @return
     */
    static Element setRequired(ShapeContext details) {
        setPoints(details.element, details.points);
        setFillColor(details.element, details.pixelColor);
        return details.element;
    }

    /**
     * Transform a given shape. The resulting element will be appended to the document's display section.
     * @param details
     * @return
     */
    Element transform(ShapeContext details);

}
