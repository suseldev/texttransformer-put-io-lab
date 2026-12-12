package pl.put.poznan.transformer.logic;

public abstract class TransformationDecorator implements Transformation {
    private final Transformation wrapped;

    protected TransformationDecorator(Transformation wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String apply(String text) {
        return wrapped.apply(text);
    }
}
