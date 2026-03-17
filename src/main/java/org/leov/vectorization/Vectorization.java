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
