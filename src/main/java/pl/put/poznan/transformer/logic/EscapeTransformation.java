
package pl.put.poznan.transformer.logic;

import java.util.Map;

public class EscapeTransformation extends TransformationDecorator {

    private static final Map<Character, String> replacements = Map.of(
            '&', "\\&",
            '$', "\\$",
            '%', "\\%",
            '#', "\\#",
            '_', "\\_",
            '{', "\\{",
            '}', "\\}",
            '~', "\\textasciitilde{}",
            '^', "\\textasciicircum{}",
            '\\', "\\textbackslash{}"
    );

    public EscapeTransformation() {
        this(new IdentityTransformation());
    }

    public EscapeTransformation(Transformation wrapped) {
        super(wrapped);
    }

    @Override
    public String apply(String text) {
        text = super.apply(text);
        if (text == null || text.isEmpty()) {
            return text;
        }

        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            result.append(replacements.getOrDefault(c, String.valueOf(c)));
        }

        return result.toString();
    }
}
