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
