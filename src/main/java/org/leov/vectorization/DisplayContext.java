package org.leov.vectorization;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.awt.*;

public class DisplayContext {

    public final Element root;
    public final Document document;
    public final int shapeCount;
    public final Dimension originalImageSize;
    public final Dimension scaledImageSize;
    public final int scale;

    public DisplayContext(Element root, Document document, int shapeCount, Dimension original, Dimension scaled, int scale) {
        this.root = root;
        this.document = document;
        this.shapeCount = shapeCount;
        this.originalImageSize = original;
        this.scaledImageSize = scaled;
        this.scale = scale;
    }

    public Element getRoot() {
        return root;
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
