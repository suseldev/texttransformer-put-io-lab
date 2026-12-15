package pl.put.poznan.transformer.logic;

import java.util.Map;
import java.util.StringTokenizer;
import java.util.function.UnaryOperator;

/**
 * Applies transformations in the given order.
 * For example, {@code lower,capitalize} changes {@code HELLO WORLD} to {@code Hello World}.
 */
public class TextTransformer {
    /**
     * Maps each name to a constructor that wraps the previous transformation.
     */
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

    /**
     * Builds a chain from transformation names. Unknown names and null entries are skipped.
     *
     * @param transforms names or comma-separated lists of names, or {@code null} for no changes
     */
    public TextTransformer(String[] transforms) {
        transformer = buildTransformer(transforms);
    }

    /**
     * Starts with {@link IdentityTransformation} and adds each known transformation.
     *
     * @param transforms transformation names in the requested order
     * @return the complete transformation chain
     */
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

    /**
     * Runs the chain on the input text.
     *
     * @param text text to transform
     * @return the result, or the original text if no transformation was selected
     */
    public String transform(String text) {
        return transformer.apply(text);
    }
}
