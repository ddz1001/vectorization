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
import org.w3c.dom.Element;

import java.awt.*;

/**
 * Record containing context information about the current display. The document, working root element, and dimensions
 * are all included.
 */
public class DisplayContext {

    public final Element display;
    public final Document document;
    public final int shapeCount;
    public final Dimension originalImageSize;
    public final Dimension scaledImageSize;
    public final int scale;

    public DisplayContext(Element root, Document document, int shapeCount, Dimension original, Dimension scaled, int scale) {
        this.display = root;
        this.document = document;
        this.shapeCount = shapeCount;
        this.originalImageSize = original;
        this.scaledImageSize = scaled;
        this.scale = scale;
    }

    public Element getDisplay() {
        return display;
    }

    public Document getDocument() {
        return document;
    }

    public int getShapeCount() {
        return shapeCount;
    }

    public Dimension getOriginalImageSize() {
        return originalImageSize;
    }

    public Dimension getScaledImageSize() {
        return scaledImageSize;
    }

    public int getScale() {
        return scale;
    }
}
