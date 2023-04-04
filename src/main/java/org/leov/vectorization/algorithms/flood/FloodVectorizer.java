package org.leov.vectorization.algorithms.flood;

import org.apache.batik.dom.GenericDOMImplementation;
import org.leov.vectorization.*;
import org.leov.vectorization.algorithms.polyshape.Polyshape;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.stream.StreamFilter;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ImagingOpException;
import java.util.*;
import java.util.List;

public class FloodVectorizer implements Vectorizer {

    //Functional methods
    DOMImplementationProvider svgProvider = () -> {
        try {
            return DocumentBuilderFactory.newDefaultInstance().newDocumentBuilder().getDOMImplementation();
        } catch (ParserConfigurationException e) {
            throw new IllegalArgumentException(e);
        }
    }; //Java's default xml dom impl

    ElementFactory elementFactory = ElementFactory::createPolyline; //Basic polyline implementation
    ElementTransformer transformer = ElementTransformer::setRequired; //Fill and points
    ElementTransformer additionalTransform = (ctx) -> ctx.element; //No further transforms by default
    StyleProvider styleProvider = () -> Vectorization.OPTIMIZATION_CSS; //Speed optimization by default
    ScriptProvider scriptProvider = () -> ""; //No scripting by default
    AdditionalElementsFactory additionalElementsFactory = (doc) -> Collections.emptyList(); //No additional top level elements

    //Interface methods
    @Override
    public Document vectorize(BufferedImage image) {

        BufferedImageHelper helper = new BufferedImageHelper(image);
        Color clear, mark;

        //Calculate unique colors. Prefer to use smaller algo first since the large one uses several hundred kilobytes
        try {
            SmallUniqueColorOp smallOp = new SmallUniqueColorOp(helper);
            Color[] clrs = smallOp.findMarkAndClear();
            clear = clrs[0];
            mark = clrs[1];
        } catch (SmallUniqueColorOpException e) {
            //We failed here, so we will attempt with the full size op
            try {
                FullUniqueColorOp fullOp = new FullUniqueColorOp(helper);
                Color[] clrs = fullOp.findMarkAndClear();
                clear = clrs[0];
                mark = clrs[1];
            } catch (FullUniqueColorOpException ex) {
                throw new ImagingOpException("Failed to find unique colors for mark and clear");
            }
        }


        Document svg = createSVGDocument();
        Element root = createDocumentRoot(svg, helper);


        Element style = createStyle(svg);
        Element script = createScript(svg);

        Collection<Element> additional = additionalElementsFactory.elements(svg);

        //Comments if we want them
        root.appendChild( svg.createComment("Styling and scripting (if applicable)") );

        if(style != null) {
            root.appendChild(style);
        }
        if(script != null) {
            root.appendChild(script);
        }

        root.appendChild( svg.createComment("Additional top-level tags (such as filters)") );
        //Add any additional top level elements
        for(Element e : additional) {
            root.appendChild(e);
        }

        root.appendChild(svg.createComment("Graphics data"));

        //Compute polyshapes from image
        List<Polyshape> completedShapes = new ArrayList<>();

        FloodFillOp op = new FloodFillOp(image, clear, mark);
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


        //Sort, and then convert to polygonal svg elements
        completedShapes.sort( Comparator.comparingDouble(Polyshape::calculatePerimeter) );
        completedShapes.replaceAll( shape -> shape.optimize() );

        ListIterator<Polyshape> iterator = completedShapes.listIterator(completedShapes.size());
        while(iterator.hasPrevious()) {
            root.appendChild( createShapeElement(svg, iterator.previous()) );
        }

        return svg;
    }


    private Element createStyle(Document doc) {

        String style = styleProvider.style();
        if(style.length() == 0) {
            return null;
        }

        Element elem = doc.createElement("style");
        elem.setTextContent( style );

        /*
        style.setTextContent("@media (min-resolution: 2ddpx) {\n" +
                "  svg {\n" +
                "    shape-rendering: optimizeSpeed;\n" +
                "  }\n" +
                "}");
         */


        return elem;
    }

    private Element createScript(Document doc) {
        String script = scriptProvider.script();
        if(script.length() == 0) {
            return null;
        }

        Element elem = doc.createElement("script");
        elem.setTextContent( script );

        return elem;
    }
    private Element createShapeElement(Document doc, Polyshape shape) {

        //Element element = doc.createElementNS(null, "polyline");
        Element element = elementFactory.createElement(doc);
        ShapeContext ctx = detailsFromPolyshape(element, doc, shape);
        Element tfdElement = transformer.transform(ctx);

        //Possibly with additional attributes
        ctx = detailsFromPolyshape(tfdElement, doc, shape);
        tfdElement = additionalTransform.transform(ctx);


        /*
        element.setAttributeNS(null, "points", pointsToPolylineAttr(shape.getPoints()));
        element.setAttributeNS(null, "fill", colorToSvgColorString(shape.getFill()));
        //polyline.setAttributeNS(null, "stroke", colorToSvgRGBString(shape.getFill()));


        //TEST
        element.setAttributeNS(null, "onmouseover", "evt.target.setAttribute('opacity', '0.1')");
        element.setAttributeNS(null, "onmouseout", "evt.target.setAttribute('opacity', '1.0')");
         */

        return tfdElement;
    }

    private Document createSVGDocument() {
        DOMImplementation impl = svgProvider.implementation();

        return impl.createDocument("http://www.w3.org/2000/svg", "svg", null);
    }

    private Element createDocumentRoot(Document doc, BufferedImageHelper helper) {
        Element root = doc.getDocumentElement();
        root.setAttributeNS(null, "height", Integer.toString( helper.getHeight() ));
        root.setAttributeNS(null, "width",  Integer.toString( helper.getWidth() ));

        return root;
    }

    private ShapeContext detailsFromPolyshape(Element working, Document doc, Polyshape polyshape) {
        return new ShapeContext(
                working,
                doc,
                polyshape.getPoints(),
                polyshape.getFill(),
                polyshape.precalculatePerimeter(),
                polyshape.precalculateCenter()
        );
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
