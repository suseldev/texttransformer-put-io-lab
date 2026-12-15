package pl.put.poznan.transformer.logic;

import java.util.StringJoiner;
import java.util.regex.Pattern;

public class NumberToTextTransformation extends TransformationDecorator {

    private static final String[] SMALL = {
            "zero", "jeden", "dwa", "trzy", "cztery", "pięć", "sześć", "siedem", "osiem", "dziewięć",
            "dziesięć", "jedenaście", "dwanaście", "trzynaście", "czternaście", "piętnaście",
            "szesnaście", "siedemnaście", "osiemnaście", "dziewiętnaście"
    };
    private static final String[] TENS = {
            "", "", "dwadzieścia", "trzydzieści", "czterdzieści", "pięćdziesiąt",
            "sześćdziesiąt", "siedemdziesiąt", "osiemdziesiąt", "dziewięćdziesiąt"
    };
    private static final String[] HUNDREDS = {
            "", "sto", "dwieście", "trzysta", "czterysta", "pięćset", "sześćset",
            "siedemset", "osiemset", "dziewięćset"
    };
    private static final Pattern NUMBER = Pattern.compile(
            "(?<!\\d[.,])(?<!\\w)-?([0-9]{1,4})(?:[.,]([0-9]{1,2}))?\\b(?![.,]\\d)",
            Pattern.UNICODE_CHARACTER_CLASS);

    public NumberToTextTransformation() {
        this(new IdentityTransformation());
    }

    public NumberToTextTransformation(Transformation wrapped) {
        super(wrapped);
    }

    @Override
    public String apply(String text) {
        text = super.apply(text);
        if (text == null || text.isEmpty()) {
            return text;
        }

        return NUMBER.matcher(text).replaceAll(match -> {
            int whole = Integer.parseInt(match.group(1));
            String fraction = match.group(2);
            int decimal = fraction == null ? 0 : Integer.parseInt(fraction);
            if (whole == 9999 && decimal > 0) {
                return match.group();
            }
            String result = (match.group().startsWith("-") ? "minus " : "") + toWords(whole);
            if (fraction != null) {
                String prefix = fraction.length() == 2 && decimal < 10 ? "zero " : "";
                result += " przecinek " + prefix + toWords(decimal);
            }
            return result;
        });
    }

    private static String toWords(int number) {
        if (number < 20) {
            return SMALL[number];
        }

        StringJoiner words = new StringJoiner(" ");
        if (number >= 1000) {
            int thousands = number / 1000;
            if (thousands == 1) {
                words.add("tysiąc");
            } else {
                words.add(SMALL[thousands]);
                words.add(thousands <= 4 ? "tysiące" : "tysięcy");
            }
            number %= 1000;
        }
        if (number >= 100) {
            words.add(HUNDREDS[number / 100]);
            number %= 100;
        }
        if (number >= 20) {
            words.add(TENS[number / 10]);
            number %= 10;
        }
        if (number > 0) {
            words.add(SMALL[number]);
        }
        return words.toString();
    }
}
