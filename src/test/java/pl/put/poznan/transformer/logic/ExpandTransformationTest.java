
package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ExpandTransformationTest {

    private final ExpandTransformation transformation = new ExpandTransformation();

    @ParameterizedTest
    @CsvSource({
            "np., na przykład",
            "m.in., między innymi",
            "itp., i tym podobne",
            "itd., i tak dalej",
            "tzn., to znaczy",
            "prof., profesor",
            "dr, doktor"
    })
    void expandsEveryPredefinedAbbreviation(String abbreviation, String expression) {
        assertEquals(expression, transformation.apply(abbreviation));
    }

    @ParameterizedTest
    @CsvSource({
            "np., na przykład",
            "Np., Na przykład",
            "NP., NA PRZYKŁAD",
            "M.IN., MIĘDZY INNYMI",
            "Pan Prof. Kowalski, Pan Profesor Kowalski"
    })
    void preservesCase(String input, String expected) {
        assertEquals(expected, transformation.apply(input));
    }

    @Test
    void expandsEveryOccurrence() {
        assertEquals("na przykład jabłka, na przykład gruszki",
                transformation.apply("np. jabłka, np. gruszki"));
    }

    @Test
    void doesNotExpandPartsOfOtherWords() {
        String text = "droga, xnp., m.in.test, 2dr";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void keepsPunctuation() {
        assertEquals("(na przykład jabłka), i tak dalej!",
                transformation.apply("(np. jabłka), itd.!"));
    }

    @Test
    void leavesTextWithoutAbbreviationsUnchanged() {
        String text = "Zwykły tekst bez skrótów";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void handlesEmptyAndNullText() {
        assertEquals("", transformation.apply(""));
        assertNull(transformation.apply(null));
    }

    @Test
    void isAvailableInTextTransformerAsExpand() {
        TextTransformer transformer = new TextTransformer(new String[]{"expand"});
        assertEquals("Na przykład", transformer.transform("Np."));
    }

    @Test
    void worksWithAbbreviateTransformation() {
        TextTransformer transformer =
                new TextTransformer(new String[]{"abbreviate,expand"});
        assertEquals("między innymi", transformer.transform("między innymi"));
    }
}
