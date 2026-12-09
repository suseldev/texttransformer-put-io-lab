package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TextTransformerTest {

    @Test
    void upperConvertsTextToUppercase() {
        TextTransformer transformer = new TextTransformer(new String[]{"upper"});

        assertEquals("ZAŻÓŁĆ GĘŚLĄ 123!", transformer.transform("Zażółć Gęślą 123!"));
    }

    @Test
    void lowerConvertsTextToLowercase() {
        TextTransformer transformer = new TextTransformer(new String[]{"lower"});

        assertEquals("zażółć gęślą 123!", transformer.transform("ZaŻóŁć GęŚlĄ 123!"));
    }

    @Test
    void capitalizeUppercasesTheFirstLetterOfEachWord() {
        TextTransformer transformer = new TextTransformer(new String[]{"capitalize"});

        assertEquals("  Żółta\tGĘŚ!", transformer.transform("  żółta\tgĘŚ!"));
    }
}
