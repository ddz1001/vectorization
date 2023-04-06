package org.leov.vectorization;

/**
 * Utility class for accessing Vectorizer implementations, as well as constants used by the implementation.
 */
public final class Vectorization {
    public static final String OPTIMIZATION_CSS = "@media (min-resolution: 2ddpx) {\nsvg {\nshape-rendering: optimizeSpeed;\n }\n}";
    public static final String W3_SVG_NAMESPACE = "http://www.w3.org/2000/svg";
    public static final String SVG_DOC_TAG = "svg";
    public static final String SVG_STYLE_TAG = "style";
    public static final String SVG_SCRIPT_TAG = "script";
    public static final String SVG_POLYLINE = "polyline";
    public static final String SVG_POLYGON = "polygon";

    /**
     * Create a new builder for a FloodVectorizer
     * @return
     */
    public static FloodVectorizerBuilder flood() {
        return new FloodVectorizerBuilder();
    }

}
