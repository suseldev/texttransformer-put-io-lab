package pl.put.poznan.transformer.logic;

import java.util.Map;
import java.util.StringTokenizer;
import java.util.function.UnaryOperator;

public class TextTransformer {
    private static final Map<String, UnaryOperator<Transformation>> transformations = Map.of(
            "upper", UpperTransformation::new,
            "lower", LowerTransformation::new,
            "capitalize", CapitalizeTransformation::new,
            "inverse", InverseTransformation::new,
            "numbertotext", NumberToTextTransformation::new,
            "abbreviate", AbbreviateTransformation::new,
            "expand", ExpandTransformation::new,
            "escape", EscapeTransformation::new,
            "removeduplicates", RemoveDuplicatesTransformation::new
    );

    private final Transformation transformer;

    public TextTransformer(String[] transforms) {
        transformer = buildTransformer(transforms);
    }

    private static Transformation buildTransformer(String[] transforms) {
        Transformation chain = new IdentityTransformation();
        if (transforms == null) {
            return chain;
        }
        for (String sequence : transforms) {
            if (sequence == null) {
                continue;
            }
            StringTokenizer names = new StringTokenizer(sequence, ",");
            while (names.hasMoreTokens()) {
                UnaryOperator<Transformation> decorate = transformations.get(names.nextToken().strip());
                if (decorate != null) {
                    chain = decorate.apply(chain);
                }
            }
        }
        return chain;
    }

    public String transform(String text) {
        return transformer.apply(text);
    }
}
