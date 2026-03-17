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
