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
        text = super.apply(text);
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.toUpperCase(Locale.ROOT);
    }
}
