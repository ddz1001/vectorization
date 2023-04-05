package org.leov.vectorization.algorithms.polyshape;

import java.awt.*;
import java.util.*;
import java.util.List;

public class Polyshape {

    public enum PolyshapeConnection {
        FIRST_TO_FIRST(true), //First point to their first point
        FIRST_TO_LAST(true), //First point to their last point
        LAST_TO_LAST(true), //Last point to their last point
        LAST_TO_FIRST(true), //Last point to their first point
        NONE_CONNECT(false),  //None can connect
        NONE_COMPLETE(false);  //Shape already complete

        final boolean connecting;

        PolyshapeConnection(boolean connecting) {
            this.connecting = connecting;
        }

        public boolean isConnecting() {
            return connecting;
        }
    }

    private enum RelType {
        HORIZONTAL,
        VERTICAL,
        NONE
    }

    LinkedList<Point> points;
    Color fill;

    double calculatedPerimeter = 0;
    Point calculatedCenter = null;

    public Polyshape() {
        points = new LinkedList<>();
    }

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

    public boolean isComplete() {
        return pointsEqual(points.peekFirst(), points.peekLast());
    }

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

    public Color getFill() {
        return fill;
    }

    public void setFill(Color fill) {
        this.fill = fill;
    }

    public int size() {
        return points.size();
    }

    public void multiplyAll(int value) {
        for(Point p : points) {
            p.x *= value;
            p.y *= value;
        }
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

    //Inner class to just clear the perimeter of the shape whenever the points are changed, added, removed
    private class PShapeLL extends LinkedList<Polyshape> {

        public PShapeLL() {
            super();
        }

        public PShapeLL(Collection<? extends Polyshape> c) {
            super(c);
        }

        private void clearPerim() {
            //Simple utility to reset the perimeter on any point operation
            if(isPrecalculatedPerimeter()) {
                clearPrecalculatedPerimeter();
            }

        }

        @Override
        public void addFirst(Polyshape polyshape) {
            clearPerim();
            super.addFirst(polyshape);
        }

        @Override
        public void addLast(Polyshape polyshape) {
            clearPerim();
            super.addLast(polyshape);
        }

        @Override
        public void clear() {
            clearPerim();
            super.clear();
        }
    }
}
