package org.leov.vectorization.algorithms.polyline;

import java.awt.*;

public class PolylineFragment {
    Point axy;
    Point bxy;
    Color color;

    PolylineFragment ca;
    PolylineFragment cb;

    static enum PolylineConnection {
        CLOSED,
        A,
        B,
        OPEN
    }

    public PolylineFragment(Point axy, Point bxy, Color color) {
        this.axy = axy;
        this.bxy = bxy;
        this.color = color;
        ca = null;
        cb = null;
    }

    public PolylineConnection[] testConnection(PolylineFragment other) {


        //Connect our A point to other
        if(ca == null) {
            //Attempt to connect A to A
            if(other.ca == null) {
                if(checkEq(this.axy, other.axy)) {
                    return new PolylineConnection[]{PolylineConnection.A, PolylineConnection.A};
                }
            }
            //Attempt to connect A to B
            if(other.cb == null) {
                if(checkEq(this.axy, other.bxy)) {
                    return new PolylineConnection[]{PolylineConnection.A, PolylineConnection.B};
                }
            }
        }

        //Connect our B point to other
        if(cb == null) {
            //Attempt to connect B to A
            if(other.ca == null) {
                if(checkEq(this.bxy, other.axy)) {
                    return new PolylineConnection[]{PolylineConnection.B, PolylineConnection.A};
                }
            }
            //Attempt to connect B to B
            if(other.cb == null) {
                if(checkEq(this.bxy, other.bxy)) {
                    return new PolylineConnection[]{PolylineConnection.B, PolylineConnection.B};
                }
            }
        }

        //We can't connect anything
        return new PolylineConnection[] { PolylineConnection.CLOSED };
    }

    public boolean connect(PolylineFragment other) {
        PolylineConnection[] result = testConnection(other);

        if(result.length == 1) {
            return false;
        }
        else {
            if( result[0] == PolylineConnection.A ) {
                this.ca = other;

            }
            else {
                this.cb = other;

            }

            if( result[1] == PolylineConnection.A ) {
                other.ca = this;
            }
            else {
                other.cb = this;
            }


            return true;
        }
    }

    public PolylineFragment previous() {
        return ca;
    }

    public PolylineFragment next() {
        return cb;
    }

    public PolylineFragment disconnectA() {
        if(ca != null) {
            PolylineFragment other = ca;

            if(other.ca == this) {
                other.ca = null;
            }
            else if(other.cb == this) {
                other.cb = null;
            }

            ca = null;
            return other;
        }

        return null;
    }

    public PolylineFragment disconnectB() {
        if(cb != null) {
            PolylineFragment other = cb;

            if(other.ca == this) {
                other.ca = null;
            }
            else if(other.cb == this) {
                other.cb = null;
            }

            cb = null;
            return other;
        }

        return null;

    }

    public PolylineConnection status() {
        if(ca == null && cb == null) {
            return PolylineConnection.OPEN;
        }
        else if(ca == null) {
            return PolylineConnection.A;
        }
        else if(cb == null) {
            return PolylineConnection.B;
        }
        else {
            return PolylineConnection.CLOSED;
        }
    }

    public PolylineConnection connectingATo() {
        if(ca == null) {
            return PolylineConnection.OPEN;
        }
        else {
            PolylineFragment other = ca;
            if(other.ca == this) {
                return PolylineConnection.A;
            }
            else {
                return PolylineConnection.B;
            }
        }
    }

    public PolylineConnection connectingBTo() {
        if(cb == null) {
            return PolylineConnection.OPEN;
        }
        else {
            PolylineFragment other = cb;
            if(other.ca == this) {
                return PolylineConnection.A;
            }
            else {
                return PolylineConnection.B;
            }
        }
    }

    private static boolean checkEq(Point a, Point b) {
        return a.equals(b);
    }






}
