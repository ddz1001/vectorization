package org.leov.vectorization;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.awt.*;
import java.util.List;

/**
 * Contextual information for a given shape. Including its points, parent document, working element, pixel color,
 * and dimensional information.
 */
public class ShapeContext {
    public final Element element;
    public final Document document;
    public final List<Point> points;
    public final Color pixelColor;
    public final double perimeter;
    public final Point center;


    public ShapeContext(Element element, Document document, List<Point> points, Color pixelColor, double perimeter, Point center) {
        this.element = element;
        this.document = document;
        this.points = points;
        this.pixelColor = pixelColor;
        this.perimeter = perimeter;
        this.center = center;
    }

    public Element getElement() {
        return element;
    }

    public Document getDocument() {
        return document;
    }

    public List<Point> getPoints() {
        return points;
    }

    public Color getPixelColor() {
        return pixelColor;
    }

    public double getPerimeter() {
        return perimeter;
    }

    public Point getCenter() {
        return center;
    }
}
