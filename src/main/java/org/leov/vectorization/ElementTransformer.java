package org.leov.vectorization;

import org.w3c.dom.Element;

import java.awt.Point;
import java.awt.Color;
import java.util.List;

@FunctionalInterface
public interface ElementTransformer {

    static void setPoints(Element element, List<Point> points) {
        element.setAttributeNS(null, "points", VectorizationUtils.pointsToSvgCoordinates(points));
    }

    static void setFillColor(Element element, Color color) {
        element.setAttributeNS(null, "fill", VectorizationUtils.colorToSvgRgb(color));
    }

    static Element setRequired(ShapeContext details) {
        setPoints(details.element, details.points);
        setFillColor(details.element, details.pixelColor);
        return details.element;
    }

    Element transform(ShapeContext details);

}
