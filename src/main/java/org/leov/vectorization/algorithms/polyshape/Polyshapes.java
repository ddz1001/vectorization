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

public class Polyshapes {

    public static Polyshape square(Point point) {

        return Polyshape.polyshape(
            adj(point, 0, 0),
            adj(point, 1, 0),
            adj(point, 1, 1),
            adj(point, 0, 1),
            adj(point, 0,0)
        );
    }

    public static Polyshape[] parallelHorizontal(Point point) {
        return new Polyshape[] {
            Polyshape.polyshape(
                adj(point, 0,0),
                adj(point, 1,0)
            ),
            Polyshape.polyshape(
                adj(point, 0,1),
                adj(point,1,1)
            )
        };
    }

    public static Polyshape[] parallelVertical(Point point) {
        return new Polyshape[] {
            Polyshape.polyshape(
                adj(point, 0,0),
                adj(point, 0,1)
            ),
            Polyshape.polyshape(
                adj(point, 1,0),
                adj(point,1,1)
            )
        };
    }

    public static Polyshape lineNorth(Point point) {
        return Polyshape.polyshape(
            adj(point, 0,0),
            adj(point, 1,0)
        );
    }

    public static Polyshape lineEast(Point point) {
        return Polyshape.polyshape(
            adj(point, 1,0),
            adj(point, 1,1)
        );
    }

    public static Polyshape lineSouth(Point point) {
        return Polyshape.polyshape(
                adj(point, 0,1),
                adj(point, 1,1)
        );
    }

    public static Polyshape lineWest(Point point) {
        return Polyshape.polyshape(
                adj(point, 0,0),
                adj(point, 0,1)
        );
    }

    public static Polyshape cornerNorthEast(Point point) {
        return Polyshape.polyshape(
                adj(point, 0,0),
                adj(point, 1,0),
                adj(point, 1,1)
        );
    }

    public static Polyshape cornerSouthEast(Point point) {
        return Polyshape.polyshape(
                adj(point, 1,0),
                adj(point, 1,1),
                adj(point, 0,1)
        );
    }

    public static Polyshape cornerSouthWest(Point point) {
        return Polyshape.polyshape(
                adj(point, 1,1),
                adj(point, 0,1),
                adj(point, 0,0)
        );
    }

    public static Polyshape cornerNorthWest(Point point) {
        return Polyshape.polyshape(
                adj(point, 0,1),
                adj(point, 0,0),
                adj(point, 1,0)
        );
    }

    public static Polyshape horseshoeOpenNorth(Point point) {
        return Polyshape.polyshape(
                adj(point, 0,0),
                adj(point, 0,1),
                adj(point, 1,1),
                adj(point, 1, 0)
        );
    }

    public static Polyshape horseshoeOpenEast(Point point) {
        return Polyshape.polyshape(
                adj(point, 1,0),
                adj(point, 0,0),
                adj(point, 0,1),
                adj(point, 1, 1)
        );
    }

    public static Polyshape horseshoeOpenSouth(Point point) {
        return Polyshape.polyshape(
                adj(point, 1,1),
                adj(point, 1,0),
                adj(point, 0,0),
                adj(point, 0, 1)
        );
    }

    public static Polyshape horseshoeOpenWest(Point point) {
        return Polyshape.polyshape(
                adj(point, 0,0),
                adj(point, 1,0),
                adj(point, 1,1),
                adj(point, 0, 1)
        );
    }

    public static PolyshapePrimitive fromPattern(int rgb, int rgbN, int rgbE, int rgbS, int rgbW) {
        //Construct a truth table from the bitmap pattern, checking which colors are different
        boolean[] truthTable = { rgb != rgbN, rgb != rgbE, rgb != rgbS, rgb != rgbW  };
        return PolyshapePrimitive.getFromTruthTable(truthTable);
    }

    public static Polyshape[] fromPrimitive(Point point, PolyshapePrimitive primitive) {
        switch (primitive) {

            case SQUARE -> {
                return new Polyshape[]{ square(point) };
            }
            case PARALLEL_VERTICAL -> {
                return parallelVertical(point);
            }
            case PARALLEL_HORIZONTAL -> {
                return parallelHorizontal(point);
            }
            case LINE_NORTH -> {
                return new Polyshape[]{ lineNorth(point) };
            }
            case LINE_EAST -> {
                return new Polyshape[]{ lineEast(point) };
            }
            case LINE_SOUTH -> {
                return new Polyshape[]{ lineSouth(point) };
            }
            case LINE_WEST -> {
                return new Polyshape[]{ lineWest(point) };
            }
            case CORNER_NORTHEAST -> {
                return new Polyshape[]{ cornerNorthEast(point) };
            }
            case CORNER_SOUTHEAST -> {
                return new Polyshape[]{ cornerSouthEast(point) };
            }
            case CORNER_SOUTHWEST -> {
                return new Polyshape[]{ cornerSouthWest(point) };
            }
            case CORNER_NORTHWEST -> {
                return new Polyshape[]{ cornerNorthWest(point) };
            }
            case HORSESHOE_NORTH -> {
                return new Polyshape[]{ horseshoeOpenNorth(point) };
            }
            case HORSESHOE_EAST -> {
                return new Polyshape[]{ horseshoeOpenEast(point) };
            }
            case HORSESHOE_SOUTH -> {
                return new Polyshape[]{ horseshoeOpenSouth(point) };
            }
            case HORSESHOE_WEST -> {
                return new Polyshape[]{ horseshoeOpenWest(point) };
            }
            default -> {
                return new Polyshape[]{};
            }
        }
    }

    public static Point adj(Point p, int x, int y) {
        return new Point( p.x + x, p.y + y );
    }



}
