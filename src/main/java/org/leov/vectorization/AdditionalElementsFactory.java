package org.leov.vectorization;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.util.Collection;

@FunctionalInterface
public interface AdditionalElementsFactory {

    Collection<Element> elements(Document document);

}
