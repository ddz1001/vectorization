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

import java.util.Arrays;

public enum PolyshapePrimitive {

    NONE(false, false, false, false),
    SQUARE(true, true, true, true),
    PARALLEL_VERTICAL(false, true, false, true),
    PARALLEL_HORIZONTAL(true, false, true, false),
    LINE_NORTH(true, false, false, false),
    LINE_EAST(false, true, false, false),
    LINE_SOUTH(false, false, true, false),
    LINE_WEST(false, false, false, true),
    CORNER_NORTHEAST(true, true, false, false),
    CORNER_SOUTHEAST(false, true, true, false),
    CORNER_SOUTHWEST(false, false, true, true),
    CORNER_NORTHWEST(true, false, false, true),
    HORSESHOE_NORTH(false, true, true, true),
    HORSESHOE_EAST(true, false, true, true),
    HORSESHOE_SOUTH(true, true, false, true),
    HORSESHOE_WEST(true, true, true, false);


    private final boolean[] TRUTH_TABLE;


    PolyshapePrimitive(boolean north, boolean east, boolean south, boolean west) {
        TRUTH_TABLE = new boolean[]{north, east, south, west};
    }

    public boolean[] getTruthTable() {
        return Arrays.copyOf(TRUTH_TABLE, TRUTH_TABLE.length);
    }

    public static PolyshapePrimitive getFromTruthTable(boolean[] truthTable) {
        PolyshapePrimitive select = NONE;

        for(PolyshapePrimitive primitive : PolyshapePrimitive.values()) {
            if(Arrays.equals(truthTable, primitive.TRUTH_TABLE)) {
                select = primitive;
                break;
            }
        }

        return select;
    }
}
