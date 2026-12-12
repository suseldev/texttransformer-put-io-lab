
package pl.put.poznan.transformer.logic;

import java.util.Map;
import java.util.function.UnaryOperator;

public class EscapeTransformation implements UnaryOperator<String> {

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

    @Override
    public String apply(String text) {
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
