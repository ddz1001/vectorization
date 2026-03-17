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
 * Builder class for the FloodVectorizer implementation. Once built a vectorizer is built, no further modifications can
 * be made.
 */
public class FloodVectorizerBuilder {

    private FloodVectorizer vectorizer;
    boolean complete;

    public FloodVectorizerBuilder() {
        vectorizer = new FloodVectorizer();
    }

    /**
     * Use the specified DOMImplementationProvider. By default, FloodVectorizer uses Java's built-in
     * DOMImplementation for building svg documents. One might prefer to use a more specialized version,
     * such as Batik.
     * @param provider
     * @return this
     * @throws NullPointerException if provider is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingDOMProvider(DOMImplementationProvider provider) {
        except();
        exceptArg(provider);

        vectorizer.svgProvider = provider;

        return this;
    }

    /**
     * Set a partial transform to use on each shape element. A partial transform is performed after a full transform.
     * These are distinct from one-another, because by default, several attributes must be set on a shape to ensure lossless
     * conversion, namely, the <code>points</code> and <code>fill</code> attributes.
     * <br><br>
     * For convenience, the user can define a partial-transform to further edit a shape after those required fields have
     * been set. One might want to add additional attributes, a unique identifier, or wrap it in another element, such as
     * an svg &lt;g&gt; element.
     * @param transformer
     * @return this
     * @throws NullPointerException if transformer is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingPartialTransform(ShapeTransformer transformer) {
        except();
        exceptArg(transformer);

        vectorizer.additionalShapeTransform = transformer;

        return this;
    }

    /**
     * Override the primary transform operation. By default, the primary transform will set the required <code>points</code>
     * and <code>fill</code> attributes on a shape. One can override this behavior if they so chose, but if these attributes
     * are not set, one runs the risk of lossy conversion, or broken shapes.
     * <br><br>
     * A full transform is called before a partial transform. It is generally better to simply provide a partial transform.
     * @param transformer
     * @return this
     * @throws NullPointerException if transformer is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingFullTransform(ShapeTransformer transformer) {
        except();
        exceptArg(transformer);

        vectorizer.shapeTransformer = transformer;

        return this;
    }

    /**
     * Override the graphics element factory. By default, an svg <code>&lt;polygon&gt;</code> is created with no further
     * attributes or children. Attributes and children may be added later via full-transform (providing the base set of rendering attributes)
     * and then with an optional partial-transform.
     * @param factory
     * @return this
     * @throws NullPointerException if factory is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingElementFactory(ShapeFactory factory) {
        except();
        exceptArg(factory);

        vectorizer.shapeFactory = factory;

        return this;
    }

    /**
     * Provide a collection of elements to be included at the top level of the document. This might include filters or definitions
     * that are not automatically generated.
     * @param factory
     * @return this
     * @throws NullPointerException if factory is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingExtraTopLevel(AdditionalElementsFactory factory) {
        except();
        exceptArg(factory);

        vectorizer.additionalElementsFactory = factory;

        return this;
    }

    /**
     * Include the provided script in an svg &lt;script&gt; element. Provided data is inserted as raw text data
     * @param scriptProvider
     * @return this
     * @throws NullPointerException if scriptProvider is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingScript(ScriptProvider scriptProvider) {
        except();
        exceptArg(scriptProvider);

        vectorizer.scriptProvider = scriptProvider;

        return this;
    }

    /**
     * Include the provided Cascading-Style-Sheet style in the document, under a &lt;style&gt; element at the top level of the
     * document.
     * @param styleProvider
     * @return this
     * @throws NullPointerException if styleProvider is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingStyle(StyleProvider styleProvider) {
        except();
        exceptArg(styleProvider);

        vectorizer.styleProvider = styleProvider;

        return this;
    }

    /**
     * Set a partial transform to use on the display element. By default, the display element is the document root. All graphical
     * elements are appended to the display. One might want to transform the display such that the elements are added to a &lt;g&gt;
     * element rather than the document root. When this partial-transform is called, required fields are already set on the document root.
     * One can override this behavior by providing a full-transform.
     * @param transformer
     * @return this
     * @throws NullPointerException if transformer is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingPartialDisplayTransform(DisplayTransformer transformer) {
        except();
        exceptArg(transformer);

        vectorizer.additionalDisplayTransform = transformer;

        return this;
    }

    /**
     * Override the initial transform of the display element. By default, the display element is the document root. All graphical
     * elements are appended to the display. Unlike partial-transform where required attributes are set prior to calling, no required
     * attributes are set. If one wishes to override this, it is advisable to ensure that all required attributes are set first. It is
     * generally more convenient to simply provide a partial-transform rather than a full-transform of the display element.
     * @param transformer
     * @return this
     * @throws NullPointerException if transformer is null
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingFullDisplayTransform(DisplayTransformer transformer) {
        except();
        exceptArg(transformer);

        vectorizer.displayTransformer = transformer;

        return this;
    }

    /**
     * Indicate whether or not line optimization should be used. Line optimization iterates through generated points,
     * and simplifies them per the operation in Polyshape.optimize(). By default, this is set to true.
     * @param value the value to set
     * @return this
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingLineOptimization(boolean value) {
        except();

        vectorizer.optimizeLines = value;

        return this;
    }

    /**
     * Indicate a scaling factor for the shapes. Any scaling factor above 1 will result in every shape being scaled
     * by that magnitude, as indicated by the Polyshape.multiplyAll() method. By default, a scale of '1' is used.
     * @param scale the scale to multiply
     * @return this
     * @throws IllegalArgumentException if scale is 0 or negative
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingScale(int scale) {
        except();
        exceptScale(scale);

        vectorizer.scale = scale;

        return this;
    }

    /**
     * Indicate whether basic comments should be automatically generated in the document.
     * This is set to false by default.
     * @param value the value
     * @return this
     * @throws IllegalStateException if builder has completed
     */
    public FloodVectorizerBuilder usingComments(boolean value) {
        except();

        vectorizer.comments = value;

        return this;
    }

    /**
     * Complete this builder and return a completed implementation of Vectorizer. This builder will
     * return a FloodVectorizer with the provided values.
     * Once this method is called, no further operations may be performed on this builder.
     * @return vectorizer
     * @throws IllegalStateException if builder has completed
     */
    public Vectorizer build() {
        except();
        complete = true;
        return vectorizer;
    }
    private void except() {
        if(complete) {
            throw new IllegalStateException("Cannot modify after builder has completed");
        }
    }

    private void exceptArg(Object arg) {
        if(arg == null) {
            throw new NullPointerException();
        }
    }

    private void exceptScale(int scale) {
        if(scale == 0) {
            throw new IllegalArgumentException("Cannot set scale to 0");
        }
        else if(scale < 0) {
            throw new IllegalArgumentException("Scale cannot be a negative number");
        }
    }

}
