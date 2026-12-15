package pl.put.poznan.transformer.logic;

/**
 * Base class for transformations that run after another transformation.
 * Subclasses call {@code super.apply(text)} to get the previous result.
 */
public abstract class TransformationDecorator implements Transformation {
    private final Transformation wrapped;

    /**
     * Wraps the previous transformation.
     *
     * @param wrapped transformation to run first
     */
    protected TransformationDecorator(Transformation wrapped) {
        this.wrapped = wrapped;
    }

    /**
     * Runs the wrapped transformation.
     *
     * @param text input text
     * @return the result of the wrapped transformation
     */
    @Override
    public String apply(String text) {
        return wrapped.apply(text);
    }
}
