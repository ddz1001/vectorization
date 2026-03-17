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
