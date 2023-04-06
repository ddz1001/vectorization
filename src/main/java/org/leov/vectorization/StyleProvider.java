package org.leov.vectorization;

/**
 * Provider for a Cascading Style Sheet style, as a string
 */
@FunctionalInterface
public interface StyleProvider {
    /**
     * Return a style
     * @return
     */
    String style();
}
