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
