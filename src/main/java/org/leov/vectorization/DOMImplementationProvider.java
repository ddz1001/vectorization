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
