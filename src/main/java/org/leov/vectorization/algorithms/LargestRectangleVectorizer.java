package org.leov.vectorization.algorithms;

import org.apache.batik.dom.GenericDOMImplementation;
import org.leov.vectorization.BufferedImageHelper;
import org.leov.vectorization.Vectorizer;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.Queue;

public class LargestRectangleVectorizer implements Vectorizer {
    BufferedImageHelper helper;
    BufferedImageHelper debug;
    @Override
    public Document vectorize(BufferedImage image) {
        helper = new BufferedImageHelper(image);
        debug = new BufferedImageHelper( deepCopy(image) );

        int blank = Color.WHITE.getRGB();
        Queue<ColorizedRectangle> rectangles = new LinkedList<>();

        for(int y = 0; y < helper.getHeight(); y++) {
            for(int x = 0; x < helper.getWidth(); x++) {
                if(helper.getPixel(x,y) != blank) {
                    ColorizedRectangle rectangle = calculateLargestRectangle(x,y);
                    fillRect(rectangle);
                    rectangles.add(rectangle);
                }
            }
        }



        //spit out the file for debug
        try {
            ImageIO.write(debug.getImage(), "bmp", Paths.get("src/test/resources/rect.bmp").toFile());
            System.out.println(rectangles.size());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        DOMImplementation impl = GenericDOMImplementation.getDOMImplementation();
        Document document = impl.createDocument("http://www.w3.org/2000/svg", "svg", null);
        Element root = document.getDocumentElement();
        root.setAttributeNS(null, "height", Integer.toString( helper.getHeight() ));
        root.setAttributeNS(null, "width",  Integer.toString( helper.getWidth() ));

        while(!rectangles.isEmpty()) {
            ColorizedRectangle rectangle = rectangles.poll();
            root.appendChild( createRectangle(document, rectangle.x, rectangle.y, rectangle.height, rectangle.width, rectangle.getColor().getRGB()) );
        }

        return document;
    }

    private Element createRectangle(Document doc, int x, int y, int height, int width, int rgb) {

        Color color = new Color(rgb);
        String cString = String.format("rgb(%d,%d,%d)", color.getRed(), color.getGreen(), color.getBlue());

        Element rect = doc.createElementNS(null,"rect");

        rect.setAttributeNS(null, "x", Integer.toString(x));
        rect.setAttributeNS(null, "y", Integer.toString(y));
        rect.setAttributeNS(null, "width", Integer.toString(width));
        rect.setAttributeNS(null, "height", Integer.toString(height));
        rect.setAttributeNS(null, "fill", cString);


        //Debug
        rect.setAttributeNS(null, "stroke", "black");
        rect.setAttributeNS(null, "stroke-width", "0px");

        rect.setAttributeNS(null, "onmouseover", "evt.target.setAttribute('stroke-width', '2px')");
        rect.setAttributeNS(null, "onmouseout", "evt.target.setAttribute('stroke-width', '0px')");

        return rect;
    }


    private ColorizedRectangle calculateLargestRectangle(int x, int y) {
        int rgb = helper.getPixel(x,y);
        int width = advanceX(x,y, rgb) - x;
        int height = 1;
        while(helper.withinBounds(x,y+height) && strideX(x,y + height,width + x, rgb) ) {
            height++;
        }
        ColorizedRectangle rectangle = new ColorizedRectangle(x,y,width,height);
        rectangle.setColor(new Color(rgb));
        return rectangle;
    }

    private void fillRect(ColorizedRectangle rectangle) {
        Graphics2D graphics2D = helper.getImage().createGraphics();
        graphics2D.setColor(Color.WHITE);
        graphics2D.fillRect(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
        graphics2D.dispose();

        Graphics2D graphics2Da = debug.getImage().createGraphics();
        //graphics2Da.setColor(rectangle.getColor());
        graphics2Da.setColor(Color.WHITE);
        graphics2Da.fillRect(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
        //graphics2Da.setColor(Color.BLACK);
        //graphics2Da.drawRect(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
        graphics2Da.dispose();
    }

    private int advanceX(int x, int y, int rgb) {
        while( helper.withinBounds(x,y) && helper.getPixel(x,y) == rgb) {
            x++;
        }

        return x;
    }

    private boolean strideX(int x,int y, int end, int rgb) {
        boolean val = true;
        while(x < end) {
            if(helper.getPixel(x,y) != rgb) {
                val = false;
                break;
            }
            x++;
        }

        return val;
    }

    static BufferedImage deepCopy(BufferedImage bi) {
        ColorModel cm = bi.getColorModel();
        boolean isAlphaPremultiplied = cm.isAlphaPremultiplied();
        WritableRaster raster = bi.copyData(null);
        return new BufferedImage(cm, raster, isAlphaPremultiplied, null);
    }

}
