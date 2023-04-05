package org.leov.vectorization;

public class FloodVectorizerBuilder {

    private FloodVectorizer vectorizer;
    boolean complete;

    public FloodVectorizerBuilder() {
        vectorizer = new FloodVectorizer();
    }

    public FloodVectorizerBuilder usingDOMProvider(DOMImplementationProvider provider) {
        except();
        exceptArg(provider);

        vectorizer.svgProvider = provider;

        return this;
    }

    public FloodVectorizerBuilder usingPartialTransform(ShapeTransformer transformer) {
        except();
        exceptArg(transformer);

        vectorizer.additionalShapeTransform = transformer;

        return this;
    }

    public FloodVectorizerBuilder usingFullTransform(ShapeTransformer transformer) {
        except();
        exceptArg(transformer);

        vectorizer.shapeTransformer = transformer;

        return this;
    }

    public FloodVectorizerBuilder usingElementFactory(ShapeFactory factory) {
        except();
        exceptArg(factory);

        vectorizer.shapeFactory = factory;

        return this;
    }

    public FloodVectorizerBuilder usingExtraTopLevel(AdditionalElementsFactory factory) {
        except();
        exceptArg(factory);

        vectorizer.additionalElementsFactory = factory;

        return this;
    }

    public FloodVectorizerBuilder usingScript(ScriptProvider scriptProvider) {
        except();
        exceptArg(scriptProvider);

        vectorizer.scriptProvider = scriptProvider;

        return this;
    }

    public FloodVectorizerBuilder usingStyle(StyleProvider styleProvider) {
        except();
        exceptArg(styleProvider);

        vectorizer.styleProvider = styleProvider;

        return this;
    }

    public FloodVectorizerBuilder usingPartialDisplayTransform(DisplayTransformer transformer) {
        except();
        exceptArg(transformer);

        vectorizer.additionalDisplayTransform = transformer;

        return this;
    }

    public FloodVectorizerBuilder usingFullDisplayTransform(DisplayTransformer transformer) {
        except();
        exceptArg(transformer);

        vectorizer.displayTransformer = transformer;

        return this;
    }

    public FloodVectorizerBuilder usingLineOptimization(boolean value) {
        except();

        vectorizer.optimizeLines = value;

        return this;
    }

    public FloodVectorizerBuilder usingScale(int scale) {
        except();
        exceptScale(scale);

        vectorizer.scale = scale;

        return this;
    }

    public FloodVectorizerBuilder usingComments(boolean value) {
        except();

        vectorizer.comments = value;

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
