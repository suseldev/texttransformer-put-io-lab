package pl.put.poznan.transformer.logic;

public final class IdentityTransformation implements Transformation {
    @Override
    public String apply(String text) {
        return text;
    }
}
