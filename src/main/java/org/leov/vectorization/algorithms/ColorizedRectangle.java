package org.leov.vectorization.algorithms;

import java.awt.*;

public class ColorizedRectangle extends Rectangle {

    private Color color;

    public ColorizedRectangle() {
    }

    public ColorizedRectangle(Rectangle r) {
        super(r);
    }

    public ColorizedRectangle(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    public ColorizedRectangle(int width, int height) {
        super(width, height);
    }

    public ColorizedRectangle(Point p, Dimension d) {
        super(p, d);
    }

    public ColorizedRectangle(Point p) {
        super(p);
    }

    public ColorizedRectangle(Dimension d) {
        super(d);
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
