package pl.put.poznan.transformer.logic;

import java.util.regex.Pattern;

public class RemoveDuplicatesTransformation extends TransformationDecorator {

    private static final Pattern REPEATED_WORDS = Pattern.compile(
            "(?<![\\p{L}\\p{N}])([\\p{L}\\p{N}]+)(?:\\s+\\1)+(?![\\p{L}\\p{N}])",
            Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

    public RemoveDuplicatesTransformation() {
        this(new IdentityTransformation());
    }

    public RemoveDuplicatesTransformation(Transformation wrapped) {
        super(wrapped);
    }

    @Override
    public String apply(String text) {
        text = super.apply(text);
        if (text == null || text.isEmpty()) {
            return text;
        }
        return REPEATED_WORDS.matcher(text).replaceAll("$1");
    }
}
