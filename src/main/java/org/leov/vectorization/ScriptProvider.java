package org.leov.vectorization;

/**
 * Provider for a script, represented by a string
 */
@FunctionalInterface
public interface ScriptProvider {
    /**
     * Return a script
     * @return
     */
    String script();
}
