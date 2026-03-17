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

import java.awt.*;
import java.util.BitSet;

class FullUniqueColorOp {

    BufferedImageHelper bufferedImageHelper;

    public FullUniqueColorOp(BufferedImageHelper bufferedImageHelper) {
        this.bufferedImageHelper = bufferedImageHelper;
    }


    public Color[] findMarkAndClear() throws FullUniqueColorOpException {
        //Assuming java uses a long[] to back this, it will use roughly 300kb of memory
        BitSet colors = new BitSet(256 * 256 * 256);

        for (int x = 0; x < bufferedImageHelper.getWidth(); x++) {
            for (int y = 0; y < bufferedImageHelper.getHeight(); y++) {

                int argb = bufferedImageHelper.getPixel(x, y); //returned automatically as ARGB;
                int rgb = argb & 0x00FFFFFF;

                colors.set(rgb);
            }
        }

        int nextA = colors.nextClearBit(0);
        if (nextA == -1 || nextA == colors.size() - 1) {
            throw new FullUniqueColorOpException("Could not find unique color for clear");
        }

        int nextB = colors.nextClearBit(nextA + 1);


        Color clear = new Color(nextA);
        Color mark = new Color(nextB);

        return new Color[]{clear, mark};
    }
}


