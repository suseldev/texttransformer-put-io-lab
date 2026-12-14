package pl.put.poznan.transformer.logic;

import java.util.Locale;

public class UpperTransformation extends TransformationDecorator {

    public UpperTransformation() {
        this(new IdentityTransformation());
    }

    public UpperTransformation(Transformation wrapped) {
        super(wrapped);
    }

    @Override
    public String apply(String text) {
        return super.apply(text).toUpperCase(Locale.ROOT);
    }
}
