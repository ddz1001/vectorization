package org.leov.vectorization;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

@FunctionalInterface
public interface ElementFactory {

    static Element createPolyline(Document svgDocument) {
       return svgDocument.createElement("polyline");
    }

    Element createElement(Document svgDocument);
}
