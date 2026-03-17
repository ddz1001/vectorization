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

import org.leov.vectorization.algorithms.flood.FloodFillPolyshapeGenerator;
import org.leov.vectorization.algorithms.polyshape.Polyshape;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;

/**
 * Most basic vectorization algorithm, using a modified version of flood-fill to calculate shape boundaries.
 * Regions of an image are consolidated into discrete polygons. Hollow shapes within an image are handled by layering
 * internal regions along the z-axis, so that no information is lost.
 * <br><br>
 * By default, straight lines are optimized to reduce the number of points per shape.
 */
public class FloodVectorizer implements Vectorizer {

    //Functional methods
    DOMImplementationProvider svgProvider = DOMImplementationProvider::javaDefault; //Java's default xml dom impl, we might prefer to use batik in other implementations

    ShapeFactory shapeFactory = ShapeFactory::createPolyline; //Basic polyline implementation
    ShapeTransformer shapeTransformer = ShapeTransformer::setRequired; //Fill and points
    ShapeTransformer additionalShapeTransform = (ctx) -> ctx.element; //No further transforms by default
    DisplayTransformer displayTransformer = DisplayTransformer::setRequired; //Add height and width properties by default
    DisplayTransformer additionalDisplayTransform = (ctx) -> ctx.display; //No further transformations on the document root
    StyleProvider styleProvider = () -> Vectorization.OPTIMIZATION_CSS; //Speed optimization by default
    ScriptProvider scriptProvider = () -> ""; //No scripting by default
    AdditionalElementsFactory additionalElementsFactory = (doc) -> Collections.emptyList(); //No additional top level elements
    int scale = 1;
    boolean optimizeLines = true;
    boolean comments = false;

    public FloodVectorizer() {
    }

    //Interface methods
    @Override
    public Document vectorize(BufferedImage image) {
        exceptNull(image);

        Document svg = createSVGDocument();
        Element root = svg.getDocumentElement();

        Element style = createStyle(svg);
        Element script = createScript(svg);

        Collection<Element> additional = additionalElementsFactory.elements(svg);

        //Comments if we want them
        if(comments) root.appendChild( svg.createComment("Styling and scripting (if applicable)") );

        if(style != null) {
            root.appendChild(style);
        }
        if(script != null) {
            root.appendChild(script);
        }

        if(comments) root.appendChild( svg.createComment("Additional top-level tags (such as filters)") );

        //Add any additional top level elements
        for(Element e : additional) {
            root.appendChild(e);
        }

        if(comments) root.appendChild(svg.createComment("Graphics data"));

        //Compute polyshapes from image
        List<Polyshape> completedShapes = FloodFillPolyshapeGenerator.generateFromImage(image, scale, optimizeLines);


        Element display = displayTransformer.transform(ctxFromImage(root, svg, completedShapes.size(), image, scale));
        display = additionalDisplayTransform.transform(ctxFromImage(display, svg, completedShapes.size(), image, scale));

        ListIterator<Polyshape> iterator = completedShapes.listIterator(completedShapes.size());
        while(iterator.hasPrevious()) {
            display.appendChild( createShapeElement(svg, iterator.previous()) );
        }

        return svg;
    }


    private Element createStyle(Document doc) {

        String style = styleProvider.style();
        if(style.length() == 0) {
            return null;
        }

        Element elem = doc.createElement(Vectorization.SVG_STYLE_TAG);
        elem.setTextContent( style );


        return elem;
    }

    private Element createScript(Document doc) {
        String script = scriptProvider.script();
        if(script.length() == 0) {
            return null;
        }

        Element elem = doc.createElement(Vectorization.SVG_SCRIPT_TAG);
        elem.setTextContent( script );

        return elem;
    }
    private Element createShapeElement(Document doc, Polyshape shape) {

        Element element = shapeFactory.createElement(doc);
        ShapeContext ctx = ctxFromPolyshape(element, doc, shape);
        Element tfdElement = shapeTransformer.transform(ctx);

        //Possibly with additional attributes
        ctx = ctxFromPolyshape(tfdElement, doc, shape);
        tfdElement = additionalShapeTransform.transform(ctx);


        return tfdElement;
    }

    private Document createSVGDocument() {
        DOMImplementation impl = svgProvider.implementation();

        return impl.createDocument(Vectorization.W3_SVG_NAMESPACE, Vectorization.SVG_DOC_TAG, null);
    }

    private ShapeContext ctxFromPolyshape(Element working, Document doc, Polyshape polyshape) {
        return new ShapeContext(
                working,
                doc,
                polyshape.getPoints(),
                polyshape.getFill(),
                polyshape.precalculatePerimeter(),
                polyshape.precalculateCenter()
        );
    }

    private DisplayContext ctxFromImage(Element working, Document doc, int shapeCount, BufferedImage image, int scale) {
        Dimension original = new Dimension(image.getWidth(), image.getHeight());
        Dimension scaled = new Dimension(original.width * scale, original.height * scale);

        return new DisplayContext(working, doc, shapeCount, original, scaled, scale);
    }

    private void exceptNull(Object n) {
        if(n == null) {
            throw new NullPointerException("Argument cannot be null");
        }
    }
}
