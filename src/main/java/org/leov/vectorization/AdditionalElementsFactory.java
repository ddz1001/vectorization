package org.leov.vectorization;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.util.Collection;

/**
 * Defines a method for creating additional, top-level xml elements for a document.
 */
@FunctionalInterface
public interface AdditionalElementsFactory {
    /**
     * Produce a collection of Elements to be added to the top level of the provided document. This could include defs or
     * filters that are not automatically generated.
     * @param document
     * @return
     */
    Collection<Element> elements(Document document);

}
