package org.leov.vectorization.algorithms.polyline;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

public class PolylineChain implements Iterable<PolylineFragment> {

    PolylineFragment first;








    @Override
    public Iterator<PolylineFragment> iterator() {
        return null;
    }

    @Override
    public void forEach(Consumer<? super PolylineFragment> action) {
        Iterable.super.forEach(action);
    }

    @Override
    public Spliterator<PolylineFragment> spliterator() {
        return Iterable.super.spliterator();
    }
}
