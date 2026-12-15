package pl.put.poznan.transformer.logic;

/**
 * Returns the input unchanged. It is the first step in each transformation chain.
 */
public final class IdentityTransformation implements Transformation {
    /**
     * Leaves the text as it is.
     *
     * @param text input text
     * @return the same text, including {@code null}
     */
    @Override
    public String apply(String text) {
        return text;
    }
}
