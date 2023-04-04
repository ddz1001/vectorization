package org.leov.vectorization.algorithms.flood;

import org.leov.vectorization.BufferedImageHelper;

import java.awt.*;
import java.util.BitSet;

class SmallUniqueColorOp {

    BufferedImageHelper bufferedImageHelper;

    public SmallUniqueColorOp(BufferedImageHelper bufferedImageHelper) {
        this.bufferedImageHelper = bufferedImageHelper;
    }

    public Color[] findMarkAndClear() throws SmallUniqueColorOpException {

        BitSet reds = new BitSet(256);
        BitSet greens = new BitSet(256);
        BitSet blues = new BitSet(256);

        for(int x = 0; x < bufferedImageHelper.getWidth() ; x++) {
            for(int y = 0; y < bufferedImageHelper.getHeight(); y++) {

                int rgb = bufferedImageHelper.getPixel(x,y); //returned automatically as ARGB;

                //We don't want to flood the heap with awt.Color objects for every pixel
                int red =   (rgb >> 16)   & 0x000000FF;
                int green = (rgb >> 8 )   & 0x000000FF;
                int blue =  (rgb)         & 0x000000FF;

                reds.set(red);
                greens.set(green);
                blues.set(blue);
            }
        }

        Color clearColor = findUniqueAndSet(reds, greens, blues);
        Color markColor = findUniqueAndSet(reds, greens, blues);

        return new Color[]{clearColor, markColor};
    }

    Color findUniqueAndSet(BitSet reds, BitSet greens, BitSet blues) throws SmallUniqueColorOpException {
        int red = reds.nextClearBit(0);
        int green = greens.nextClearBit(0);
        int blue = blues.nextClearBit(0);

        if(red != -1) {
            reds.set(red);
            return new Color(red, 0, 0);
        }
        else if(green != -1) {
            greens.set(green);
            return new Color(0, green, 0);
        }
        else if(blue != -1) {
            blues.set(blue);
            return new Color(0,0,blue);
        }
        else {
            throw new SmallUniqueColorOpException("Could not find fast unique color in image");
        }

    }

}
