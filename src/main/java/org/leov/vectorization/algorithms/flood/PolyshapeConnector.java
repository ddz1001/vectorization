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


package org.leov.vectorization.algorithms.flood;

import org.leov.vectorization.algorithms.polyshape.Polyshape;
import org.leov.vectorization.algorithms.polyshape.Polyshapes;

import java.util.*;

public class PolyshapeConnector {

    public static List<Polyshape> connectAll(Deque<Polyshape> fragments) {

        List<Polyshape> completed = new ArrayList<>();

        if(!fragments.isEmpty()) {
            int lastsize, cursize;
            Polyshape shape, cur = null;

            while(!fragments.isEmpty()) {
                shape = fragments.poll();
                while(!shape.isComplete()) {
                    lastsize = fragments.size();

                    for (int i = 0; i < lastsize; i++) {
                        cur = fragments.poll();


                        if (shape.checkConnection(cur).isConnecting()) {
                            shape = shape.merge(cur);
                        }
                        else {
                            fragments.add(cur);
                        }
                    }

                    cursize = fragments.size();
                    if(lastsize == cursize) {
                        throw new IllegalStateException("Uncompleted shape had no possible connections in fragment pool");
                    }
                }

                completed.add(shape);

            }
        }
        return completed;

    }

}
