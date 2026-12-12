
package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EscapeTransformationTest {

    private final Transformation transformation = new EscapeTransformation(new IdentityTransformation());

    @Test
    void escapesTextFromUserStory() {
        assertEquals("John Smith \\& Sons",
                transformation.apply("John Smith & Sons"));

        assertEquals("10\\$", transformation.apply("10$"));
    }

    @Test
    void escapesEverySpecialCharacter() {
        assertEquals("\\&", transformation.apply("&"));
        assertEquals("\\$", transformation.apply("$"));
        assertEquals("\\%", transformation.apply("%"));
        assertEquals("\\#", transformation.apply("#"));
        assertEquals("\\_", transformation.apply("_"));
        assertEquals("\\{", transformation.apply("{"));
        assertEquals("\\}", transformation.apply("}"));
        assertEquals("\\textasciitilde{}", transformation.apply("~"));
        assertEquals("\\textasciicircum{}", transformation.apply("^"));
        assertEquals("\\textbackslash{}", transformation.apply("\\"));
    }

    @Test
    void escapesMultipleSpecialCharacters() {
        assertEquals("Cena: 10\\$, rabat: 20\\%",
                transformation.apply("Cena: 10$, rabat: 20%"));
    }

    @Test
    void escapesRepeatedCharacters() {
        assertEquals("\\&\\&", transformation.apply("&&"));
    }

    @Test
    void doesNotEscapeGeneratedReplacementsAgain() {
        assertEquals("\\textbackslash{}\\{\\}",
                transformation.apply("\\{}"));
    }

    @Test
    void leavesRegularTextUnchanged() {
        String text = "Zażółć gęślą jaźń 123!";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void handlesEmptyAndNullText() {
        assertEquals("", transformation.apply(""));
        assertNull(transformation.apply(null));
    }

    @Test
    void isAvailableInTextTransformerAsEscape() {
        TextTransformer transformer = new TextTransformer(new String[]{"escape"});
        assertEquals("A \\& B", transformer.transform("A & B"));
    }

    @Test
    void worksWithOtherTransformations() {
        TextTransformer transformer =
                new TextTransformer(new String[]{"upper,escape"});

        assertEquals("HELLO \\& WORLD \\textasciitilde{}",
                transformer.transform("hello & world ~"));
    }
}
