package pl.put.poznan.transformer.logic;

import org.apache.catalina.valves.rewrite.InternalRewriteMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.function.UnaryOperator;

public class TextTransformer {

    private static final Map<String, UnaryOperator<String>> transformations = Map.of(
            "upper", UnaryOperator.identity(),
            "lower", UnaryOperator.identity(),
            "capitalize", UnaryOperator.identity(),
            "inverse", UnaryOperator.identity(),
            "numbertotext", UnaryOperator.identity(),
            "abbreviate", UnaryOperator.identity(),
            "expand", UnaryOperator.identity(),
            "escape", UnaryOperator.identity(),
            "removeduplicates", UnaryOperator.identity()
    );

    private final List<UnaryOperator<String>> operations = new ArrayList<>();

    public TextTransformer(String[] transforms) {
        if (transforms == null) {
            return;
        }
        for (String sequence : transforms) {
            if (sequence == null) {
                continue;
            }
            StringTokenizer names = new StringTokenizer(sequence, ",");
            while (names.hasMoreTokens()) {
                UnaryOperator<String> operation = transformations.get(names.nextToken().strip());
                if (operation != null) {
                    operations.add(operation);
                }
            }
        }
    }

    public String transform(String text) {
        for (UnaryOperator<String> operation : operations) {
            text = operation.apply(text);
        }
        return text;
    }
}
