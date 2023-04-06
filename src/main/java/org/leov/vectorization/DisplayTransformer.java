package org.leov.vectorization;

import org.w3c.dom.Element;

/**
 * Transform the display element
 */
@FunctionalInterface
public interface DisplayTransformer {

    /**
     * Set required, top level attributes, height and width, for a document
     * @param ctx
     * @return
     */
    static Element setRequired(DisplayContext ctx ){
        ctx.display.setAttributeNS(null, "height", Integer.toString( ctx.scaledImageSize.height));
        ctx.display.setAttributeNS(null, "width",  Integer.toString( ctx.scaledImageSize.width ));

        return ctx.display;
    }

    /**
     * Transform the provided display. This could be adding additional attributes, or even building a new element to be
     * used for the display. For instance, it might be useful to use a &lt;g&gt; element as a container for the graphical elements, rather than just having all elements
     * exist under the &lt;svg&gt; element.
     * It is good practice to set the required height and width on the document root using this.
     * @param ctx
     * @return
     */
    Element transform(DisplayContext ctx);

}
