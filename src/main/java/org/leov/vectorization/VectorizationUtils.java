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
