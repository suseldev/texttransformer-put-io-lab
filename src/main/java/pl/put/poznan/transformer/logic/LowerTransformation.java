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
        text = super.apply(text);
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.toLowerCase(Locale.ROOT);
    }
}
