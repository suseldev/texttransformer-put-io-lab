package pl.put.poznan.transformer.logic;

public class InverseTransformation extends TransformationDecorator {

    public InverseTransformation() {
        this(new IdentityTransformation());
    }

    public InverseTransformation(Transformation wrapped) {
        super(wrapped);
    }

    @Override
    public String apply(String text) {
        text = super.apply(text);
        if (text == null || text.isEmpty()) {
            return text;
        }

        int[] characters = text.codePoints().toArray();
        StringBuilder result = new StringBuilder(text.length());

        for (int i = 0; i < characters.length; i++) {
            int reversed = characters[characters.length - 1 - i];
            if (Character.isUpperCase(characters[i])) {
                reversed = Character.toUpperCase(reversed);
            } else {
                reversed = Character.toLowerCase(reversed);
            }
            result.appendCodePoint(reversed);
        }

        return result.toString();
    }
}
