package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class NumberToTextTransformationTest {

    private final NumberToTextTransformation transformation = new NumberToTextTransformation();

    @ParameterizedTest
    @CsvSource({
            "0, zero",
            "-7, minus siedem",
            "12, dwanaście",
            "40, czterdzieści",
            "105, sto pięć",
            "217, dwieście siedemnaście",
            "999, dziewięćset dziewięćdziesiąt dziewięć",
            "1000, tysiąc",
            "1001, tysiąc jeden",
            "2024, dwa tysiące dwadzieścia cztery",
            "4000, cztery tysiące",
            "5000, pięć tysięcy",
            "9999, dziewięć tysięcy dziewięćset dziewięćdziesiąt dziewięć",
            "'1000,01', tysiąc przecinek zero jeden",
            "-9998.99, minus dziewięć tysięcy dziewięćset dziewięćdziesiąt osiem przecinek dziewięćdziesiąt dziewięć",
            "'2,5', dwa przecinek pięć",
            "0.05, zero przecinek zero pięć",
            "'123,45', sto dwadzieścia trzy przecinek czterdzieści pięć",
            "1000.00, tysiąc przecinek zero zero"
    })
    void convertsNumbersToPolishWords(String input, String expected) {
        assertEquals(expected, transformation.apply(input));
    }

    @Test
    void convertsNumbersInTextAndKeepsPunctuation() {
        assertEquals("Wpłać sto złotych, potem dwadzieścia jeden.",
                transformation.apply("Wpłać 100 złotych, potem 21."));
    }

    @Test
    void skipsUnsupportedNumbersAndPartsOfWords() {
        String text = "10000 9999,01 12345 3.141 0,001 A12 7B";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void skipsNumbersWithNonAsciiDigits() {
        // Weird Unicode digits that pass isDigit test ~ suseldev
        String text = "𝟙𝟚 １２ 1２ 1,２ ３.4";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void handlesEmptyAndNullText() {
        assertEquals("", transformation.apply(""));
        assertNull(transformation.apply(null));
    }

    @Test
    void worksInTransformationChain() {
        TextTransformer transformer = new TextTransformer(new String[]{"numbertotext,upper"});
        assertEquals("PIĘĆ", transformer.transform("5"));
    }
}
