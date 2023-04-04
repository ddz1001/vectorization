package org.leov.vectorization.algorithms.flood;

import org.leov.vectorization.*;

public class FloodVectorizerBuilder {

    private FloodVectorizer vectorizer;
    boolean complete;

    public FloodVectorizerBuilder() {
        vectorizer = new FloodVectorizer();
    }

    public FloodVectorizerBuilder usingDOMProvider(DOMImplementationProvider provider) {
        except();

        vectorizer.svgProvider = provider;

        return this;
    }

    public FloodVectorizerBuilder usingPartialTransform(ElementTransformer transformer) {
        except();

        vectorizer.additionalTransform = transformer;

        return this;
    }

    public FloodVectorizerBuilder usingFullTransform(ElementTransformer transformer) {
        except();

        vectorizer.transformer = transformer;

        return this;
    }

    public FloodVectorizerBuilder usingElementFactory(ElementFactory factory) {
        except();

        vectorizer.elementFactory = factory;

        return this;
    }

    public FloodVectorizerBuilder usingExtraTopLevel(AdditionalElementsFactory factory) {
        except();

        vectorizer.additionalElementsFactory = factory;

        return this;
    }

    public FloodVectorizerBuilder usingScript(ScriptProvider scriptProvider) {
        except();

        vectorizer.scriptProvider = scriptProvider;

        return this;
    }

    public FloodVectorizerBuilder usingStyle(StyleProvider styleProvider) {
        except();

        vectorizer.styleProvider = styleProvider;

        return this;
    }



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

}
