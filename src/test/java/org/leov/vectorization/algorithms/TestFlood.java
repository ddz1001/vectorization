package org.leov.vectorization.algorithms;

import org.apache.batik.dom.GenericDOMImplementation;
import org.junit.jupiter.api.Test;
import org.leov.vectorization.FloodVectorizer;
import org.leov.vectorization.Vectorization;
import org.leov.vectorization.algorithms.flood.FloodFillOp;
import org.leov.vectorization.algorithms.flood.PolyshapeConnector;
import org.leov.vectorization.algorithms.polyshape.Polyshape;
import org.leov.vectorization.utils.AttributeBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.imageio.ImageIO;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.BitSet;
import java.util.Deque;
import java.util.List;

public class TestFlood {


    @Test
    public void testFloodFill() throws IOException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/test.png").toFile() );

        FloodFillOp op = new FloodFillOp(image, Color.WHITE, Color.BLACK);
        op.clear(0,0);

        ImageIO.write(image, "png", Paths.get("src/test/resources/output/testout.png").toFile());

    }

    @Test
    public void testFloodFillOp() throws IOException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/smallest.png").toFile() );

        FloodFillOp op = new FloodFillOp(image, Color.WHITE, Color.BLACK);
        Deque queue = op.mark(0,0); //Should be exactly 21


        List<Polyshape> completed = PolyshapeConnector.connectAll(queue);

        ImageIO.write(image, "png", Paths.get("src/test/resources/output/smallestout.png").toFile());

    }

    @Test
    public void testFloodFillVectorize() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/smallest_wshapes.png").toFile() );

        FloodVectorizer vectorizer = new FloodVectorizer();
        Document document = vectorizer.vectorize(image);
        writeXml(document, Path.of("src/test/resources/output/smallest_wshapes.svg"));
    }

    @Test
    public void testSmallMap() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/smaller.bmp").toFile() );

        FloodVectorizer vectorizer = new FloodVectorizer();
        Document document = vectorizer.vectorize(image);
        writeXml(document, Path.of("src/test/resources/output/smaller.svg"));
    }

    @Test
    public void testBig() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/provinces.bmp").toFile() );

        FloodVectorizer vectorizer = new FloodVectorizer();
        Document document = vectorizer.vectorize(image);
        writeXml(document, Path.of("src/test/resources/output/provinces.svg"));
    }

    @Test
    public void testBigWithBuilder() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/provinces.bmp").toFile() );

        Document document = Vectorization.flood().usingDOMProvider(GenericDOMImplementation::getDOMImplementation).build().vectorize(image);

        writeXml(document, Path.of("src/test/resources/output/provinces.svg"));
    }

    @Test
    public void testBigWithHighlighter() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/provinces.bmp").toFile() );

        Document document = Vectorization.flood()
                .usingPartialDisplayTransform( dtx -> {
                    Element g = dtx.document.createElement("g");
                    dtx.root.appendChild(g);
                    g.setAttribute("id", "content");
                    return g;
                } )
                .usingPartialTransform(
                        ctx -> AttributeBuilder.builder(ctx.element)
                                .attribute("onmouseover", "evt.target.setAttribute('opacity', '0.1')")
                                .attribute("onmouseout", "evt.target.setAttribute('opacity', '1.0')")
                                .attribute("stroke", "black")
                                .attribute("stroke-width", "2px")
                                .done())
                .usingScale(3)
                .build()
                .vectorize(image);

        writeXml(document, Path.of("src/test/resources/output/provinces.svg"));
    }

    @Test
    public void testBigDetailed() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/provinces.bmp").toFile() );

        Document document = Vectorization.flood()
                .usingPartialTransform( ctx -> {
                  Element g = ctx.document.createElement("g");
                  Element centerCirlce = ctx.document.createElement("circle");
                  AttributeBuilder.builder(centerCirlce)
                          .attribute("cx", String.valueOf(ctx.center.x))
                          .attribute("cy", String.valueOf(ctx.center.y))
                          .attribute("r", "1")
                          .done();
                  Element title = ctx.document.createElement("title");
                  title.setTextContent("Perimeter is: " + ctx.perimeter);

                  AttributeBuilder.builder(ctx.element)
                            .attribute("onmouseover", "evt.target.setAttribute('opacity', '0.1')")
                            .attribute("onmouseout", "evt.target.setAttribute('opacity', '1.0')")
                            .done();

                  ctx.element.appendChild(title);
                  g.appendChild(centerCirlce);
                  g.appendChild(ctx.element);

                  return g;
                })
                .build()
                .vectorize(image);

        writeXml(document, Path.of("src/test/resources/output/provinces.svg"));

    }

    @Test
    public void testBigFullyInteractive() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/provinces.bmp").toFile() );

        Document document = Vectorization.flood()
                .usingPartialTransform( ctx -> {
                    Element g = ctx.document.createElement("g");
                    Element centerCirlce = ctx.document.createElement("circle");
                    AttributeBuilder.builder(centerCirlce)
                            .attribute("cx", String.valueOf(ctx.center.x))
                            .attribute("cy", String.valueOf(ctx.center.y))
                            .attribute("r", "1")
                            .done();
                    Element title = ctx.document.createElement("title");
                    title.setTextContent("Perimeter is: " + ctx.perimeter);

                    Element overlayText = ctx.document.createElement("text");
                    AttributeBuilder.builder(overlayText)
                                .attribute("x", String.valueOf(ctx.center.x))
                                .attribute("y", String.valueOf(ctx.center.y))
                                .attribute("fill", "white")
                                .attribute("font-size", "2px")
                                .done();
                    overlayText.setTextContent("I.D.");


                    AttributeBuilder.builder(ctx.element)
                            .attribute("onmouseover", "over(evt.target)")
                            .attribute("onmouseout", "out(evt.target)")
                            .attribute("onmousedown", "clicked(evt.target)")
                            .done();

                    ctx.element.appendChild(title);
                    g.appendChild(centerCirlce);
                    g.appendChild(ctx.element);
                    g.appendChild(overlayText);

                    return g;
                })
                .usingScript( () ->
                        "function clicked(target) { \ntarget.setAttribute('fill', 'black'); \n}\n " +
                        "function over(target) {\n target.setAttribute('opacity', '0.1');\n }\n" +
                        "function out(target) {\n target.setAttribute('opacity', '1.0');\n }\n")
                .build()
                .vectorize(image);

        writeXml(document, Path.of("src/test/resources/output/provinces.svg"));

    }

    @Test
    public void testOpti() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/square.png").toFile() );

        FloodVectorizer vectorizer = new FloodVectorizer();
        Document document = vectorizer.vectorize(image);
        writeXml(document, Path.of("src/test/resources/output/square.svg"));
    }

    private static void writeXml(Document doc,
                                 Path path)
            throws TransformerException, IOException {

        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");

        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(Files.newOutputStream(path));

        transformer.transform(source, result);

    }

    @Test
    public void sanity() {
        BitSet set = new BitSet(8);

        int index = set.nextSetBit(0);
        System.out.println(index);
    }


}
