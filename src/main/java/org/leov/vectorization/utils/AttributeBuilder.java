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
