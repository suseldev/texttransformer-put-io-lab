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

    @Test
    void testCommaSeparatedNames() {
        TextTransformer transformer = new TextTransformer(new String[]{"lower,capitalize"});

        assertEquals("Hello World", transformer.transform("HELLO wORLD"));
    }

    @Test
    void testArrayOrder() {
        TextTransformer transformer = new TextTransformer(new String[]{"upper,lower", "capitalize"});

        assertEquals("Hello World", transformer.transform("HELLO wORLD"));
    }

    @Test
    void testRepeatedOperations() {
        TextTransformer transformer = new TextTransformer(new String[]{"lower,upper,lower"});

        assertEquals("hello", transformer.transform("Hello"));
    }

    @Test
    void testWhitespace() {
        TextTransformer transformer = new TextTransformer(new String[]{" lower  ,\tcapitalize "});

        assertEquals("Hello World", transformer.transform("HELLO wORLD"));
    }

    @Test
    void testUnknownName() {
        TextTransformer transformer = new TextTransformer(new String[]{"lower,unknown,capitalize"});

        assertEquals("Hello World", transformer.transform("HELLO wORLD"));
    }

    @Test
    void testEmptyNames() {
        TextTransformer transformer = new TextTransformer(new String[]{",lower,, ,", "", "  ", ",capitalize,"});

        assertEquals("Hello World", transformer.transform("HELLO wORLD"));
    }

    @Test
    void testNullElement() {
        TextTransformer transformer = new TextTransformer(new String[]{"lower", null, "capitalize"});

        assertEquals("Hello World", transformer.transform("HELLO wORLD"));
    }

    @Test
    void testEmptyArray() {
        TextTransformer transformer = new TextTransformer(new String[0]);

        assertEquals("Hello WORLD", transformer.transform("Hello WORLD"));
    }

    @Test
    void testNullArray() {
        TextTransformer transformer = new TextTransformer(null);

        assertEquals("Hello WORLD", transformer.transform("Hello WORLD"));
    }
}
