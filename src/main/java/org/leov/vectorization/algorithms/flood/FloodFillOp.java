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
import org.leov.vectorization.algorithms.polyshape.PolyshapePrimitive;
import org.leov.vectorization.algorithms.polyshape.Polyshapes;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.function.Consumer;

public class FloodFillOp {

    BufferedImageHelper bufferedImageHelper;
    Color clear;
    Color mark;

    public FloodFillOp(BufferedImage image, Color clearColor, Color markColor) {
        bufferedImageHelper = new BufferedImageHelper(image);
        clear = clearColor;
        mark = markColor;
    }

    public Deque<Polyshape> mark(int x, int y) {
        Deque<Polyshape> shapes = new LinkedList<>();

        int color = bufferedImageHelper.getPixel(x,y);
        fill(mark.getRGB(), x,y, point -> {
            int[] data = simplifyAdjacent(color, point );
            PolyshapePrimitive primitive = Polyshapes.fromPattern(data[0], data[1], data[2], data[3], data[4]);

            if(primitive != PolyshapePrimitive.NONE) {
                shapes.addAll(List.of(Polyshapes.fromPrimitive(point, primitive)));
            }

        });
        clear(x,y);
        shapes.forEach( s -> s.setFill(new Color(color)) ); //We need to make sure they all have the same color

        return shapes;
    }

    public void clear(int x, int y) {
        fill(clear.getRGB(), x,y, (val) -> {});
    }

    public void fill(int color, int x, int y, Consumer<Point> onVisit) {
        Queue<Point> queue = new LinkedList<>();

        queue.add(new Point(x,y));
        int replace = bufferedImageHelper.getPixel(x,y);

        while(!queue.isEmpty()) {
            Point n = queue.poll();

            if(bufferedImageHelper.getPixel( n.x,n.y ) == replace) {

                onVisit.accept(n);
                bufferedImageHelper.setPixel(n.x,n.y, color);

                addIfValid(n.x-1, n.y, queue);
                addIfValid(n.x+1, n.y, queue);
                addIfValid(n.x, n.y-1, queue);
                addIfValid(n.x, n.y+1, queue);
            }
        }
    }

    public boolean regionMarked(int x, int y) {
        if(bufferedImageHelper.withinBounds(x,y)) {
            return bufferedImageHelper.getPixel(x,y) == clear.getRGB();
        }
        else {
            return false;
        }
    }

    private void addIfValid(int x,int y, Queue<Point> q) {

        if(bufferedImageHelper.withinBounds(x,y)) {
            q.add(new Point(x,y));
        }

    }

    private int[] simplifyAdjacent(int baseColor, Point p) {

        int clearCol = clear.getRGB();
        int cur = bufferedImageHelper.getPixel(p.x,p.y);
        int mn = 0;

        int[] cneswRgb = new int[] { baseColor, clearCol, clearCol, clearCol, clearCol };

        if(bufferedImageHelper.withinBounds(p.x,p.y-1)) { //north
            mn = bufferedImageHelper.getPixel(p.x,p.y-1);
            if(sameOrMark(cur, mn)) cneswRgb[1] = cur;
        }
        if(bufferedImageHelper.withinBounds(p.x+1,p.y)) { //east
            mn = bufferedImageHelper.getPixel(p.x+1,p.y);
            if(sameOrMark(cur, mn)) cneswRgb[2] = cur;
        }
        if(bufferedImageHelper.withinBounds(p.x,p.y+1)) { //south
            mn = bufferedImageHelper.getPixel(p.x,p.y+1);
            if(sameOrMark(cur, mn)) cneswRgb[3] = cur;

        }
        if(bufferedImageHelper.withinBounds(p.x-1,p.y)) { //west
            mn = bufferedImageHelper.getPixel(p.x-1,p.y);
            if(sameOrMark(cur, mn)) cneswRgb[4] = cur;
        }

        return cneswRgb;
    }

    private boolean sameOrMark(int rgb, int other) {
        if(other == mark.getRGB()) {
            return true;
        }
        else {
            return rgb == other;
        }
    }


}
