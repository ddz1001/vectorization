package org.leov.vectorization.utils;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public interface MapExt extends Map {
    static <K,V> MapBuilder<K,V> using(Map<K,V> impl) {
       return MapBuilder.mutable(impl);
    }

    static <K,V> MapBuilder<K,V> usingHashMap() {
        return MapBuilder.mutable(new HashMap<>());
    }

    static <K,V> MapBuilder<K,V> usingLinkedHashMap() {
        return MapBuilder.mutable(new LinkedHashMap<>());
    }

    static <K,V> MapBuilder<K,V> usingImmutable(Map<K,V> impl) {
        return MapBuilder.immutable(impl);
    }
}
