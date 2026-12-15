package pl.put.poznan.transformer.logic;

public class CapitalizeTransformation extends TransformationDecorator {

    public CapitalizeTransformation() {
        this(new IdentityTransformation());
    }

    public CapitalizeTransformation(Transformation wrapped) {
        super(wrapped);
    }

    @Override
    public String apply(String text) {
        text = super.apply(text);
        if (text == null || text.isEmpty()) {
            return text;
        }
        StringBuilder result = new StringBuilder();
        boolean newWord = true;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isWhitespace(c)) {
                newWord = true;
            } else if (newWord && Character.isLetter(c)) {
                c = Character.toUpperCase(c);
                newWord = false;
            }

            result.append(c);
        }

        return result.toString();
    }
}
