/*
    Vectorize objects from rasters to SVG objects
    Copyright (C) 2023  Dante Zitello

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <https://www.gnu.org/licenses/>.

 */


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
