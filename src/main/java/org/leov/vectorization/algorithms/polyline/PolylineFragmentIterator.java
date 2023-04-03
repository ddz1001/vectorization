package org.leov.vectorization.algorithms.polyline;

import java.util.Iterator;
import java.util.function.Consumer;

public class PolylineFragmentIterator implements Iterator<PolylineFragment> {

    PolylineFragment last;
    PolylineFragment cur;
    PolylineFragment original;

    boolean circular = false;

    public PolylineFragmentIterator(PolylineFragment cur) {
        this.cur = cur;
        this.last = cur;
        this.original = cur;
    }

    @Override
    public boolean hasNext() {
        if(circular) {
            return false;
        }

        PolylineFragment next = pullNext();

        return next != null;
    }

    @Override
    public PolylineFragment next() {

        PolylineFragment next = pullNext();

        last = cur;
        cur = next;

        return next;
    }

    private PolylineFragment pullNext() {
        if(circular) {
            return null;
        }

        PolylineFragment next = null;
        if(cur.next() == last) {
            next = cur.previous();
        }
        else if(cur.previous() == last) {
            next = cur.next();
        }

        if( next == original ) {
            circular = true;
        }
        return next;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Cannot remove PolylineFragments");
    }

    @Override
    public void forEachRemaining(Consumer<? super PolylineFragment> action) {
        Iterator.super.forEachRemaining(action);
    }
}
