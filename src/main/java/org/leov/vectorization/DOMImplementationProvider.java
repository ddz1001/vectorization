package org.leov.vectorization;

import org.w3c.dom.DOMImplementation;

@FunctionalInterface
public interface DOMImplementationProvider {
    DOMImplementation implementation();
}
