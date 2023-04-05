package org.leov.vectorization;

import java.awt.Point;
import java.awt.Color;
import java.util.Collection;

public final class VectorizationUtils {

    public static String pointToSvgCoordinate(Point point) {
        return String.format("%d,%d", point.x, point.y);
    }

    public static String pointsToSvgCoordinates(Collection<Point> points) {
        StringBuilder builder = new StringBuilder(points.size() * 3);
        for(Point p : points) {
            builder.append( pointToSvgCoordinate(p) ).append(" ");
        }

        return builder.toString();
    }

    public static String colorToSvgRgb(Color color) {
        return String.format("rgb(%d,%d,%d)", color.getRed(), color.getGreen(), color.getBlue());
    }

    public static String colorToSvgHex(Color color) {
        return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
    }

    static void thing() {

    }

}
