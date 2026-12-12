package pl.put.poznan.transformer.logic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Locale;

public class AbbreviateTransformation extends TransformationDecorator {

    static final Map<String, String> ABBREVIATIONS = createAbbreviations();

    private static final String NOT_WORD_BEFORE = "(?<![\\p{L}\\p{N}])";
    private static final String NOT_WORD_AFTER = "(?![\\p{L}\\p{N}])";

    private static final List<Rule> RULES = new ArrayList<>();

    static {
        for (Map.Entry<String, String> entry : ABBREVIATIONS.entrySet()) {
            RULES.add(new Rule(compile(entry.getKey(), entry.getValue()), entry.getValue()));
        }
    }

    public AbbreviateTransformation() {
        this(new IdentityTransformation());
    }

    public AbbreviateTransformation(Transformation wrapped) {
        super(wrapped);
    }

    private static Map<String, String> createAbbreviations() {
        Map<String, String> abbreviations = new LinkedHashMap<>();
        abbreviations.put("na przykład", "np.");
        abbreviations.put("między innymi", "m.in.");
        abbreviations.put("i tym podobne", "itp.");
        abbreviations.put("i tak dalej", "itd.");
        abbreviations.put("to znaczy", "tzn.");
        return Collections.unmodifiableMap(abbreviations);
    }

    private static Pattern compile(String expression, String abbreviation) {
        StringBuilder regex = new StringBuilder(NOT_WORD_BEFORE).append('(');
        String[] words = expression.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                regex.append("\\s+");
            }
            regex.append(Pattern.quote(words[i]));
        }
        regex.append(')').append(NOT_WORD_AFTER);
        if (abbreviation.endsWith(".")) {
            regex.append("\\.?");
        }
        return Pattern.compile(regex.toString(), Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    }

    @Override
    public String apply(String text) {
        text = super.apply(text);
        if (text == null || text.isEmpty()) {
            return text;
        }
        for (Rule rule : RULES) {
            text = rule.pattern.matcher(text)
                    .replaceAll(match -> Matcher.quoteReplacement(matchCase(match.group(1), rule.abbreviation)));
        }
        return text;
    }

    private static String matchCase(String original, String abbreviation) {
        if (isAllUpperCase(original)) {
            return abbreviation.toUpperCase(Locale.ROOT);
        }
        if (Character.isUpperCase(original.charAt(0))) {
            return Character.toUpperCase(abbreviation.charAt(0)) + abbreviation.substring(1);
        }
        return abbreviation;
    }

    private static boolean isAllUpperCase(String text) {
        boolean hasLetter = false;
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                if (!Character.isUpperCase(c)) {
                    return false;
                }
                hasLetter = true;
            }
        }
        return hasLetter;
    }

    private static final class Rule {
        private final Pattern pattern;
        private final String abbreviation;

        private Rule(Pattern pattern, String abbreviation) {
            this.pattern = pattern;
            this.abbreviation = abbreviation;
        }
    }
}
