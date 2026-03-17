package org.leov.vectorization.algorithms;

import org.junit.jupiter.api.Test;
import org.leov.vectorization.FloodVectorizer;
import org.leov.vectorization.ShapeFactory;
import org.leov.vectorization.Vectorization;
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
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestDemonstration {

    @Test
    public void demoSimple() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/north-america.bmp").toFile() );

        FloodVectorizer vectorizer = new FloodVectorizer();
        Document document = vectorizer.vectorize(image);
        writeXml(document, Path.of("src/test/resources/demo_output/north-america.svg"));
    }

    @Test
    public void demoWithBuilder() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/north-america.bmp").toFile() );

        Document document = Vectorization.flood().build().vectorize(image);

        writeXml(document, Path.of("src/test/resources/demo_output/north-america.svg"));
    }

    @Test
    public void demoWithHighlighter() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/north-america.bmp").toFile() );

        Document document = Vectorization.flood()
                .usingPartialDisplayTransform( dtx -> {
                    Element g = dtx.document.createElement("g");
                    dtx.display.appendChild(g);
                    g.setAttribute("id", "content");
                    return g;
                } )
                .usingPartialTransform(
                        ctx -> AttributeBuilder.builder(ctx.element)
                                .attribute("onmouseover", "evt.target.setAttribute('opacity', '0.1')")
                                .attribute("onmouseout", "evt.target.setAttribute('opacity', '1.0')")
                                //.attribute("stroke", "black")
                                //.attribute("stroke-width", "2px")
                                .done())
                .usingScale(1)
                .usingElementFactory(ShapeFactory::createPolygon)
                .build()
                .vectorize(image);

        writeXml(document, Path.of("src/test/resources/demo_output/north-america.svg"));
    }

    @Test
    public void demoDetailed() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/north-america.bmp").toFile() );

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

        writeXml(document, Path.of("src/test/resources/demo_output/north-america.svg"));

    }

    @Test
    public void demoFullyInteractive() throws IOException, TransformerException {
        BufferedImage image = ImageIO.read(Paths.get("src/test/resources/north-america.bmp").toFile() );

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

                    /*
                    Element overlayText = ctx.document.createElement("text");
                    AttributeBuilder.builder(overlayText)
                            .attribute("x", String.valueOf(ctx.center.x))
                            .attribute("y", String.valueOf(ctx.center.y))
                            .attribute("fill", "white")
                            .attribute("font-size", "2px")
                            .done();
                    overlayText.setTextContent("I.D.");
                    */

                    AttributeBuilder.builder(ctx.element)
                            .attribute("onmouseover", "over(evt.target)")
                            .attribute("onmouseout", "out(evt.target)")
                            .attribute("onmousedown", "clicked(evt.target)")
                            .done();

                    ctx.element.appendChild(title);
                    g.appendChild(centerCirlce);
                    g.appendChild(ctx.element);
                    //g.appendChild(overlayText);

                    return g;
                })
                .usingScript( () ->
                        "function clicked(target) { \ntarget.setAttribute('fill', 'black'); \n}\n " +
                                "function over(target) {\n target.setAttribute('opacity', '0.1');\n }\n" +
                                "function out(target) {\n target.setAttribute('opacity', '1.0');\n }\n")
                .build()
                .vectorize(image);

        writeXml(document, Path.of("src/test/resources/demo_output/north-america.svg"));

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


}
