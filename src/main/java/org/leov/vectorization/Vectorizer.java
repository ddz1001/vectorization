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

import org.w3c.dom.Document;

import java.awt.image.BufferedImage;

/**
 * Vectorizer interface. A vectorizer is any class that is capable of transforming an input raster into a vector-based svg document.
 * In effect, this is the reverse of rasterization, where a rasterizer transforms a series of vectors (polygons, paths, primitive shapes)
 * into a bitmap raster to be displayed.
 * <br><br>
 * The vectorization process should be lossless. No information should be lost from the input raster. Each pixel in the raster
 * should map to a vector (or inside of a vector) of the resulting document. Layering of shapes along the z-axis may be done to achieve visually
 * lossless results.
 */
public interface Vectorizer {
    /**
     * Losslessly transform a raster into a vector graphics document. The underlying image may be changed in the process.
     * @param image
     * @return
     * @throws java.awt.image.ImagingOpException if the image couldn't be processed, or if the underlying algorithm could not operate on the image for any other reason
     * @throws NullPointerException if image is null
     */
    Document vectorize(BufferedImage image);

}
