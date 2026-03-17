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
