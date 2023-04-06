package org.leov.vectorization;

import org.w3c.dom.DOMImplementation;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

/**
 * Provider interface for DOM implementation.
 */
@FunctionalInterface
public interface DOMImplementationProvider {

    /**
     * Get the default DOMImplementation included in Java's standard library
     * @return
     */
    static DOMImplementation javaDefault()  {
        try {
            return DocumentBuilderFactory.newDefaultInstance().newDocumentBuilder().getDOMImplementation();
        } catch (ParserConfigurationException e) {
            throw new IllegalArgumentException(e);
        }
    }
    /**
     * Provide a DOMImplementation implementation.
     * @return
     */
    DOMImplementation implementation();
}
