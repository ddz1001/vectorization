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

import org.leov.vectorization.BufferedImageHelper;
import org.leov.vectorization.algorithms.polyshape.Polyshape;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ImagingOpException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;

public class FloodFillPolyshapeGenerator {



    public static List<Polyshape> generateFromImage(BufferedImage image, int scale, boolean optimize) {
        if(scale == 0) {
            throw new ImagingOpException("Cannot scale by 0");
        }
        else if(scale < 0) {
            throw new ImagingOpException("Cannot scale by a negative number");
        }

        BufferedImageHelper helper = new BufferedImageHelper(image);

        boolean rescale = (scale != 1);

        Color clear, mark;

        //Calculate unique colors. Prefer to use smaller algo first since the large one uses several hundred kilobytes
        try {
            SmallUniqueColorOp smallOp = new SmallUniqueColorOp(helper);
            Color[] clrs = smallOp.findMarkAndClear();
            clear = clrs[0];
            mark = clrs[1];
        } catch (SmallUniqueColorOpException e) {
            //We failed here, so we will attempt with the full size op
            try {
                FullUniqueColorOp fullOp = new FullUniqueColorOp(helper);
                Color[] clrs = fullOp.findMarkAndClear();
                clear = clrs[0];
                mark = clrs[1];
            } catch (FullUniqueColorOpException ex) {
                throw new ImagingOpException("Failed to find unique colors for mark and clear");
            }
        }

        //Compute polyshapes from image
        List<Polyshape> completedShapes = new ArrayList<>();

        FloodFillOp op = new FloodFillOp(image, clear, mark);
        for(int x = 0; x < image.getWidth(); x++) {
            for(int y = 0; y < image.getHeight(); y++) {

                if(!op.regionMarked(x,y)) {

                    Deque<Polyshape> fragments = op.mark(x,y);
                    List<Polyshape> completed = PolyshapeConnector.connectAll(fragments);

                    //If there are multiple shapes, we need to select the largest one to avoid Z fighting
                    if(completed.size() > 1) {
                        completed.sort(Comparator.comparingDouble(Polyshape::precalculatePerimeter)); //they will probably never actually be equal
                    }
                    int last = completed.size()-1;
                    completedShapes.add( completed.get( last ) );
                }
            }
        }

        //Sort, and then convert to polygonal svg elements
        completedShapes.sort( Comparator.comparingDouble(Polyshape::calculatePerimeter) );

        //Optimize if needed
        if(optimize) {
            completedShapes.replaceAll(shape -> shape.optimize());
        }

        //Rescale at the end
        if(rescale) {
            completedShapes.replaceAll(shape -> shape.multiplyAll(scale));
        }

        return completedShapes;
    }

}
