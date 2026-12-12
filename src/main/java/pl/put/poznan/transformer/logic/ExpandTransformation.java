
package pl.put.poznan.transformer.logic;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ExpandTransformation implements UnaryOperator<String> {

    private static final Map<String, String> expansions = createExpansions();
    private static final Pattern pattern = Pattern.compile(
            "(?<![\\p{L}\\p{N}])(?:" + expansions.keySet().stream()
                    .map(Pattern::quote)
                    .collect(Collectors.joining("|")) + ")(?![\\p{L}\\p{N}])",
            Pattern.CASE_INSENSITIVE);

    private static Map<String, String> createExpansions() {
        Map<String, String> result = new LinkedHashMap<>();
        AbbreviateTransformation.ABBREVIATIONS.forEach(
                (expression, abbreviation) -> result.put(abbreviation, expression));
        result.put("prof.", "profesor");
        result.put("dr", "doktor");
        return result;
    }

    @Override
    public String apply(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        return pattern.matcher(text).replaceAll(match -> {
            String abbreviation = match.group();
            String expression = expansions.get(abbreviation.toLowerCase(Locale.ROOT));

            if (abbreviation.equals(abbreviation.toUpperCase(Locale.ROOT))) {
                expression = expression.toUpperCase(Locale.ROOT);
            } else if (Character.isUpperCase(abbreviation.charAt(0))) {
                expression = Character.toUpperCase(expression.charAt(0))
                        + expression.substring(1);
            }

            return Matcher.quoteReplacement(expression);
        });
    }
}
