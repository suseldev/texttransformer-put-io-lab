package pl.put.poznan.transformer.logic;

import java.util.function.UnaryOperator;

/**
 * Represents a single text operation or a chain of operations.
 * A {@link TransformationDecorator} adds a step to the chain.
 */
public interface Transformation extends UnaryOperator<String> {
    /**
     * Applies the transformation to the given text.
     *
     * @param text input text
     * @return the transformed text
     */
    @Override
    String apply(String text);
}
