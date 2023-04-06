package org.leov.vectorization;

import java.awt.image.*;

/**
 * Simple wrapper class for a BufferedImage. Adds functionality for checking the bounds of the image.
 */
public class BufferedImageHelper {
    BufferedImage image;
    int height, width;

    public BufferedImageHelper(BufferedImage image) {
        this.image = image;

        this.height = image.getHeight();
        this.width = image.getWidth();
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public BufferedImage getImage() {
        return image;
    }

    public boolean withinBounds(int x, int y) {
        if(x >= width || y >= height) {
            return false;
        }
        else if(x < 0 || y < 0) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean isEdgePixel(int x, int y) {
        if(x == 0 || y == 0) {
            return true;
        }
        else if(x == width - 1 || y == height - 1 ) {
            return true;
        }
        else {
            return false;
        }
    }

    private void exceptXY(int x, int y) {
        if(!withinBounds(x,y)) {
            throw new ArrayIndexOutOfBoundsException(String.format("[x:%d, y:%d] is not within the bounds of the image [H:%d, W:%d] (while accessing buffer index %d)",
                    x,
                    y,
                    height,
                    width,
                    x +  (y * width)));
        }

    }

    public void setPixel(int x, int y, int rgb) {
        exceptXY(x,y);
        image.setRGB(x,y,rgb);
    }

    public int getPixel(int x, int y) {
        exceptXY(x,y);
        return image.getRGB(x,y);
    }

}
