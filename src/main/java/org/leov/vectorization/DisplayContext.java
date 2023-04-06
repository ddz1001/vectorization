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
