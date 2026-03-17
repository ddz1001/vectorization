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

import java.awt.Point;
import java.awt.Color;
import java.util.Collection;

/**
 * Utility class for common operations
 */
public final class VectorizationUtils {
    /**
     * Convert a single point into an svg-compliant 2d coordinate.
     * @param point
     * @return
     */
    public static String pointToSvgCoordinate(Point point) {
        return String.format("%d,%d", point.x, point.y);
    }

    /**
     * Convert a sequence of points into a long string of svg-compliant 2d coordinates.
     * @param points
     * @return
     */
    public static String pointsToSvgCoordinates(Collection<Point> points) {
        StringBuilder builder = new StringBuilder(points.size() * 3);
        for(Point p : points) {
            builder.append( pointToSvgCoordinate(p) ).append(" ");
        }

        return builder.toString();
    }

    /**
     * Convert a Color to an svg rgb string. Such that, rgb(rval, gval, bval)
     * @param color
     * @return
     */
    public static String colorToSvgRgb(Color color) {
        return String.format("rgb(%d,%d,%d)", color.getRed(), color.getGreen(), color.getBlue());
    }

    /**
     * Convert a Color to an svg hex string. Such that #RRGGBB
     * @param color
     * @return
     */
    public static String colorToSvgHex(Color color) {
        return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
    }

    /**
     * Convert a Color to an svg hex string. Such that #AARRGGBB
     * @param color
     * @return
     */
    public static String colorToSvgAlphaHex(Color color) {
        return String.format("#%02x%02x%02x%02x", color.getAlpha(), color.getRed(), color.getGreen(), color.getBlue());
    }

}
