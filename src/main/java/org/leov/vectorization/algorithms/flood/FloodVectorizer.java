package org.leov.vectorization.algorithms.flood;

import org.apache.batik.dom.GenericDOMImplementation;
import org.leov.vectorization.BufferedImageHelper;
import org.leov.vectorization.Vectorizer;
import org.leov.vectorization.algorithms.polyshape.Polyshape;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;

public class FloodVectorizer implements Vectorizer {

    @Override
    public Document vectorize(BufferedImage image) {
        Document svg = createSVGDocument();
        Element root = createDocumentRoot(svg, new BufferedImageHelper(image));

        root.appendChild( createStyle(svg) );

        List<Polyshape> completedShapes = new ArrayList<>();

        FloodFillOp op = new FloodFillOp(image, Color.WHITE, Color.BLACK);
        for(int x = 0; x < image.getWidth(); x++) {
            for(int y = 0; y < image.getHeight(); y++) {

                if(!op.regionMarked(x,y)) {

                    Deque<Polyshape> fragments = op.mark(x,y);
                    List<Polyshape> completed = PolyshapeConnector.connectAll(fragments);

                    if(completed.size() > 1) {
                        completed.sort(Comparator.comparingDouble(Polyshape::precalculatePerimeter)); //they will probably never actually be equal
                    }
                    int last = completed.size()-1;
                    completedShapes.add( completed.get( last ) );
                }

            }
        }

        completedShapes.sort( Comparator.comparingDouble(Polyshape::calculatePerimeter) );
        completedShapes.replaceAll( shape -> shape.optimize() );

        ListIterator<Polyshape> iterator = completedShapes.listIterator(completedShapes.size());
        while(iterator.hasPrevious()) {
            root.appendChild( createPolyline(svg, iterator.previous()) );
        }

        return svg;
    }


    private Element createStyle(Document doc) {

        Element style = doc.createElement("style");
        style.setTextContent("@media (min-resolution: 2ddpx) {\n" +
                "  svg {\n" +
                "    shape-rendering: optimizeSpeed;\n" +
                "  }\n" +
                "}");

        return style;
    }
    private Element createPolyline(Document doc, Polyshape shape) {

        Element polyline = doc.createElementNS(null, "polyline");
        polyline.setAttributeNS(null, "points", pointsToPolylineAttr(shape.getPoints()));
        polyline.setAttributeNS(null, "fill", colorToSvgColorString(shape.getFill()));
        //polyline.setAttributeNS(null, "stroke", colorToSvgRGBString(shape.getFill()));


        //TEST
        polyline.setAttributeNS(null, "onmouseover", "evt.target.setAttribute('opacity', '0.1')");
        polyline.setAttributeNS(null, "onmouseout", "evt.target.setAttribute('opacity', '1.0')");


        return polyline;
    }

    private Document createSVGDocument() {
        DOMImplementation impl = GenericDOMImplementation.getDOMImplementation();
        Document document = impl.createDocument("http://www.w3.org/2000/svg", "svg", null);

        return document;
    }

    private Element createDocumentRoot(Document doc, BufferedImageHelper helper) {
        Element root = doc.getDocumentElement();
        root.setAttributeNS(null, "height", Integer.toString( helper.getHeight() ));
        root.setAttributeNS(null, "width",  Integer.toString( helper.getWidth() ));

        return root;
    }

    private String pointToSvgCoordString(Point p) {
        return String.format("%d,%d", p.x, p.y);
    }

    private String colorToSvgColorString(Color c) {
        return String.format("rgb(%d,%d,%d)", c.getRed(), c.getGreen(), c.getBlue());
    }

    private String pointsToPolylineAttr(List<Point> points) {
        StringBuilder builder = new StringBuilder(points.size() * 3);
        for(Point p : points) {
            builder.append( pointToSvgCoordString(p) ).append(" ");
        }

        return builder.toString();
    }

}
