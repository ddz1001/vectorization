package org.leov.vectorization.utils;

import org.w3c.dom.Element;

import java.util.Map;

public class AttributeBuilder {

    private final Element working;
    private String namespace;
    private final MapBuilder<String,String> attributes;

    private boolean complete = false;

    private AttributeBuilder(Element working) {
        this.attributes = MapExt.usingLinkedHashMap();

        this.working = working;
        this.namespace = null;
    }

    public static AttributeBuilder builder(Element working) {
        return new AttributeBuilder(working);
    }

    public AttributeBuilder usingNamespace(String namespace) {
        chkexcept();

        this.namespace = namespace;
        return this;
    }

    public AttributeBuilder attribute(String attrib, String value) {
        chkexcept();

        this.attributes.with(attrib, value);
        return this;
    }

    public Element done() {
        chkexcept();

        Map<String, String> attributes = this.attributes.build();

        attributes.forEach( (k,v) -> {
            working.setAttributeNS(namespace, k,v);
        } );

        complete = true;
        return working;
    }

    private void chkexcept() {
        if(complete)
            throw new IllegalStateException("Cannot continue building on a completed element");
    }
}
