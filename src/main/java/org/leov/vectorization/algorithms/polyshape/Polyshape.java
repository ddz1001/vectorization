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


package org.leov.vectorization.algorithms.polyshape;

import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Basic representation of a 2-dimensional, immutable, polygonal shape. Points are arranged such that traversal from start to finish
 * is one-way, ergo, there are no branch points or multiple paths to follow.
 * A shape may or may not be fully completed. Meaning that the first and last points do not connect.
 * <br><br>
 * A Polyshape can be merged with another Polyshape, resulting in an entirely new shape. The shape may be rotated
 * in order to connect, however, the relationship of points will not change. For instance, Polyshape A with <code>[p1, p2, p3, p4]</code>
 * may need to be rotated to fit another shape, resulting in the reversal of the array <code>[p4, p3, p2, p1, pN...]</code>.
 * <br><br>
 * Sometimes, points may share the same x or y direction. These points can be compressed into single points. For instance,
 * the points <code>[{1,1}, {1,2}, {1,3}, {1,4}, {1,5}, {2,5}, {2,6}, {2,7}, {3,7}]</code>, can be compressed into the simpler
 * form <code>[{1,1}, {1,5}, {2,5}, {2,7}, {3,7}]</code>. This can save a lot of space when there are many straight lines
 * in an image.
 */
public class Polyshape {

    public enum PolyshapeConnection {
        /**First point to their first point*/
        FIRST_TO_FIRST(true),
        /**First point to their last point*/
        FIRST_TO_LAST(true),
        /**Last point to their last point*/
        LAST_TO_LAST(true),
        /**Last point to their first point*/
        LAST_TO_FIRST(true),
        /**None can connect*/
        NONE_CONNECT(false),
        /**Shape already complete*/
        NONE_COMPLETE(false);

        final boolean connecting;

        PolyshapeConnection(boolean connecting) {
            this.connecting = connecting;
        }

        /**
         * Is this relationship a connecting one.
         * @return true if it is
         */
        public boolean isConnecting() {
            return connecting;
        }
    }

    private enum RelType {
        HORIZONTAL,
        VERTICAL,
        NONE
    }

    private LinkedList<Point> points;
    private Color fill;

    private double calculatedPerimeter = 0;
    private Point calculatedCenter = null;

    public Polyshape() {
        points = new LinkedList<>();
    }

    /**
     * Merge this Polyshape with another Polyshape. Polyshapes are immutable, so the result is a new Polyshape.
     * @param other  Other Polyshape
     * @return new Polyshape with points merged
     */
    public Polyshape merge(Polyshape other) {

        Polyshape combined = new Polyshape();

        Iterator<Point> first = null;
        Iterator<Point> second = null;

        PolyshapeConnection connection = checkConnection(other);

        switch (connection) {
            case FIRST_TO_FIRST -> {
                first = this.points.descendingIterator();
                second = other.points.iterator();
            }
            case FIRST_TO_LAST -> {
                first = other.points.iterator();
                second = this.points.iterator();
            }
            case LAST_TO_LAST -> {
                first = this.points.iterator();
                second = other.points.descendingIterator();
            }
            case LAST_TO_FIRST -> {
                first = this.points.iterator();
                second = other.points.iterator();
            }
            case NONE_CONNECT, NONE_COMPLETE -> {
                return null;
            }
        }


        while(first.hasNext()) {
            combined.points.add(first.next());
        }

        //skip the first element of the second one
        second.next();
        while(second.hasNext()) {
            combined.points.add(second.next());
        }

        combined.fill = this.fill; //We inherit our own fill color;

        return combined;
    }

    /**
     * Create a new Polyshape with straight lines optimized into two-points each.
     * @return new optimized Polyshape
     */
    public Polyshape optimize() {
        Polyshape polyshape = new Polyshape();
        polyshape.fill = this.fill;

        ListIterator<Point> head = points.listIterator(0);
        ListIterator<Point> tail = points.listIterator(1);

         do {
            Point h = head.next();
            Point t = tail.next();
            RelType type = determineRelationship(h,t);

            if(type != RelType.NONE) {
                Point[] opt = optimizeAB(h, tail, type);

                polyshape.points.add(opt[0]);
                polyshape.points.add(opt[1]);
            }

            head = this.points.listIterator( tail.previousIndex()  );

        } while(tail.hasNext());


        return polyshape;
    }
    private Point[] optimizeAB(Point a, ListIterator<Point> iter, RelType type) {
        Point rpl = iter.previous();
        Point cur = iter.next();
        while(determineRelationship(a,cur) == type && iter.hasNext()) {
            rpl = cur;
            cur = iter.next();
        }

        return new Point[]{a, rpl};
    }

    private RelType determineRelationship(Point a, Point b) {
        if(a.x == b.x) {
            return RelType.VERTICAL;
        }
        else if(a.y == b.y) {
            return RelType.HORIZONTAL;
        }
        else {
            return RelType.NONE;
        }
    }

    /**
     * Check if this shape is complete, ergo, the last point and first points are the same
     * @return
     */
    public boolean isComplete() {
        return pointsEqual(points.peekFirst(), points.peekLast());
    }

    /**
     * Check the relationship of this Polyshape with another Polyshape
     * @param other
     * @return
     */
    public PolyshapeConnection checkConnection(Polyshape other) {
        if(isComplete()) {
            return PolyshapeConnection.NONE_COMPLETE;
        }

        if( pointsEqual( this.points.peekFirst(), other.points.peekFirst() ) ) {
            return PolyshapeConnection.FIRST_TO_FIRST;
        }
        else if( pointsEqual(this.points.peekLast(), other.points.peekLast()) ) {
            return PolyshapeConnection.LAST_TO_LAST;
        }
        else if( pointsEqual(this.points.peekLast(), other.points.peekFirst()) ) {
            return PolyshapeConnection.LAST_TO_FIRST;
        }
        else if( pointsEqual(this.points.peekFirst(), other.points.peekLast()) ) {
            return PolyshapeConnection.FIRST_TO_LAST;
        }
        else {
            return PolyshapeConnection.NONE_CONNECT;
        }
    }

    /**
     * Get the fill color of this Polyshape
     * @return
     */
    public Color getFill() {
        return fill;
    }

    /**
     * Set the fill color
     * @param fill
     */
    public void setFill(Color fill) {
        this.fill = fill;
    }

    /**
     * Get the total number of points in this Polyshape
     * @return
     */
    public int size() {
        return points.size();
    }

    public Polyshape multiplyAll(int value) {
        Polyshape polyshape = new Polyshape();
        polyshape.fill = this.fill;

        for(Point p : points) {
            polyshape.points.add( new Point( p.x * value, p.y * value ) );
        }

        return polyshape;
    }
    public strictfp double calculatePerimeter() {

        double running = 0.0d;
        double dist = 0.0d;
        if( points.size() > 1 ) {

            Iterator<Point> head = points.iterator();
            Iterator<Point> tail = points.iterator();
            tail.next(); //advance this forward
            Point h, t;
            while(tail.hasNext()) {
                h = head.next();
                t = tail.next();

                dist = h.distance(t);
                running += dist;
            }

            return running;
        }
        else {
            return 0.0d;
        }
    }

    public strictfp double precalculatePerimeter() {
        if(calculatedPerimeter == 0.0d) {
            calculatedPerimeter = calculatePerimeter();
        }

        return calculatedPerimeter;
    }

    public void clearPrecalculatedPerimeter() {
        calculatedPerimeter = 0.0d;
    }

    public boolean isPrecalculatedPerimeter() {
        return calculatedPerimeter != 0.0d;
    }

    public Point calculateCenter() {
        int avgX = 0, avgY = 0;

        int total = 0;
        for(Point p : points) {
            avgX += p.x;
            avgY += p.y;
            total++;
        }

        avgX /= total;
        avgY /= total;

        Point avgCenter = new Point(avgX, avgY);

        return avgCenter;
    }

    public Point precalculateCenter() {
        if(calculatedCenter == null) {
            calculatedCenter = calculateCenter();
        }
        return calculatedCenter;
    }

    public void clearPrecalculatedCenter() {
        calculatedCenter = null;
    }

    public boolean isPrecalculatedCenter() {
        return calculatedCenter != null;
    }


    public List<Point> getPoints() {
        return Collections.unmodifiableList( points );
    }
    public static boolean pointsEqual(Point a, Point b) {
        return a.equals(b);
    }

    public static Polyshape polyshape(Point... points) {
        Polyshape polyshape = new Polyshape();
        polyshape.points.addAll(List.of(points));
        return polyshape;
    }

    @Override
    public String toString() {
        return "Polyshape{" +
                "points=" + points +
                '}';
    }

    /**Inner class to just clear the perimeter of the shape whenever the points are changed, added, removed*/
    private class PShapeLL extends LinkedList<Polyshape> {

        public PShapeLL() {
            super();
        }

        public PShapeLL(Collection<? extends Polyshape> c) {
            super(c);
        }

        private void clearPerimAndCenter() {
            //Simple utility to reset the perimeter on any point operation
            if(isPrecalculatedPerimeter()) {
                clearPrecalculatedPerimeter();
            }
            if(isPrecalculatedCenter()) {
                clearPrecalculatedCenter();
            }
        }

        @Override
        public void addFirst(Polyshape polyshape) {
            clearPerimAndCenter();
            super.addFirst(polyshape);
        }

        @Override
        public void addLast(Polyshape polyshape) {
            clearPerimAndCenter();
            super.addLast(polyshape);
        }

        @Override
        public void clear() {
            clearPerimAndCenter();
            super.clear();
        }
    }
}
