package org.leov.vectorization;

import org.w3c.dom.Document;

import java.awt.image.BufferedImage;

public interface Vectorizer {

    public Document vectorize(BufferedImage image);

}
