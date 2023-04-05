package org.leov.vectorization;

import org.w3c.dom.Element;

@FunctionalInterface
public interface DisplayTransformer {

    static Element setRequired(DisplayContext ctx ){
        ctx.root.setAttributeNS(null, "height", Integer.toString( ctx.scaledImageSize.height));
        ctx.root.setAttributeNS(null, "width",  Integer.toString( ctx.scaledImageSize.width ));

        return ctx.root;
    }

    Element transform(DisplayContext ctx);

}
