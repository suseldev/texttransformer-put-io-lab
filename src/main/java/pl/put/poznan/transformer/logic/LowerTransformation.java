package pl.put.poznan.transformer.logic;

import java.util.Locale;

public class LowerTransformation extends TransformationDecorator {

    public LowerTransformation() {
        this(new IdentityTransformation());
    }

    public LowerTransformation(Transformation wrapped) {
        super(wrapped);
    }

    @Override
    public String apply(String text) {
        return super.apply(text).toLowerCase(Locale.ROOT);
    }
}
