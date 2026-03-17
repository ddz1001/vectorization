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
