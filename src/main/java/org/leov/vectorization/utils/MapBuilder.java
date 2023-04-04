package org.leov.vectorization.utils;

import java.util.Collections;
import java.util.Map;

public class MapBuilder<K,V> {
    private final Map<K,V> map;
    boolean complete = false;
    boolean immutable = false;

    public MapBuilder(Map<K,V> implementation) {
        this.map = implementation;
    }

    public static <K,V> MapBuilder<K,V> mutable(Map<K,V> implementation) {
        return new MapBuilder<>(implementation);
    }

    public static <K,V> MapBuilder<K,V> immutable(Map<K,V> implementation) {
        MapBuilder<K,V> bld = new MapBuilder<>(implementation);
        bld.immutable = true;

        return bld;
    }

    public MapBuilder<K,V> with(K key, V value) {
        chkexcept();

        map.put(key, value);
        return this;
    }

    public Map<K,V> build() {
        chkexcept();

        complete = true;

        if(immutable) {
            return Collections.unmodifiableMap(map);
        }
        else {
            return map;
        }
    }

    private void chkexcept() {
        if(complete) {
            throw new IllegalStateException("Cannot modify completed map");
        }
    }

}
