package org.leov.vectorization;

import org.apache.batik.dom.GenericDOMImplementation;
import org.leov.vectorization.algorithms.flood.FloodVectorizerBuilder;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.svg.SVGDocument;

import java.awt.*;
import java.awt.image.BufferedImage;

public final class Vectorization {
    public static final String OPTIMIZATION_CSS = "@media (min-resolution: 2ddpx) {\nsvg {\nshape-rendering: optimizeSpeed;\n }\n}";

    public static FloodVectorizerBuilder flood() {
        return new FloodVectorizerBuilder();
    }

}
