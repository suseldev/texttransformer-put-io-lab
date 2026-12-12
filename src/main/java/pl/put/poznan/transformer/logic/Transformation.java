package pl.put.poznan.transformer.logic;

import java.util.function.UnaryOperator;

public interface Transformation extends UnaryOperator<String> {
    @Override
    String apply(String text);
}
