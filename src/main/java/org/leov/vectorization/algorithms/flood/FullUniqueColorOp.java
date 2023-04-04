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


