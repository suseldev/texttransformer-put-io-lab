package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class InverseTransformationTest {

    private final Transformation transformation = new InverseTransformation();

    @Test
    void preservesCasePositions() {
        assertEquals("Atok am ala", transformation.apply("Ala ma kota"));
    }

    @ParameterizedTest
    @CsvSource({
            "hello, olleh",
            "HELLO, OLLEH",
            "AbCd, DcBa",
            "Hello World, Dlrow Olleh",
            "ŻóŁć, ĆłÓż",
            "12345, 54321",
            "1aB!, !bA1",
            "Kot!, !tok"
    })
    void reversesText(String input, String expected) {
        assertEquals(expected, transformation.apply(input));
    }

    @Test
    void reversesSpaces() {
        assertEquals("  dc ba ", transformation.apply(" ab cd  "));
    }

    @Test
    void singleLetter() {
        assertEquals("A", transformation.apply("A"));
        assertEquals("a", transformation.apply("a"));
    }

    @Test
    void emptyAndNull() {
        assertEquals("", transformation.apply(""));
        assertNull(transformation.apply(null));
    }

    @Test
    void doubleInverse() {
        String text = "AbCdEf";
        assertEquals(text, transformation.apply(transformation.apply(text)));
    }

    @Test
    void inverseByName() {
        TextTransformer transformer = new TextTransformer(new String[]{"inverse"});
        assertEquals("DcBa", transformer.transform("AbCd"));
    }

    @Test
    void upperThenInverse() {
        TextTransformer transformer = new TextTransformer(new String[]{"upper,inverse"});
        assertEquals("OLLEH", transformer.transform("Hello"));
    }

    @Test
    void respectsOrder() {
        TextTransformer inverseFirst = new TextTransformer(new String[]{"inverse,expand"});
        TextTransformer expandFirst = new TextTransformer(new String[]{"expand,inverse"});

        assertEquals("na przykład", inverseFirst.transform(".pn"));
        assertEquals("np.", expandFirst.transform(".pn"));
    }
}
