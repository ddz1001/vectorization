package org.leov.vectorization;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

@FunctionalInterface
public interface ShapeFactory {

    static Element createPolyline(Document svgDocument) {
       return svgDocument.createElement(Vectorization.SVG_POLYLINE);
    }

    static Element createPolygon(Document svgDocument) {
        return svgDocument.createElement(Vectorization.SVG_POLYGON);
    }

    Element createElement(Document svgDocument);
}
