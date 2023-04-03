package org.leov.vectorization.algorithms.flood;

import org.junit.jupiter.api.Test;
import org.leov.vectorization.algorithms.polyshape.Polyshape;
import org.w3c.dom.Document;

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


}
