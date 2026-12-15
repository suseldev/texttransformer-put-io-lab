package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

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

    @ParameterizedTest
    @ValueSource(strings = {"upper", "lower", "capitalize"})
    void caseTransformationsReturnNullForNullInput(String name) {
        TextTransformer transformer = new TextTransformer(new String[]{name});

        assertNull(transformer.transform(null));
    }

    @Test
    void buildsDecoratorsInTheSpecifiedOrder() {
        Transformation chain = new UpperTransformation();
        chain = new EscapeTransformation(chain);
        chain = new LowerTransformation(chain);
        chain = new AbbreviateTransformation(chain);
        chain = new CapitalizeTransformation(chain);

        TextTransformer transformer = new TextTransformer(new String[]{"upper,escape", "lower,abbreviate,capitalize"});
        String text = "NA PRZYKŁAD żÓŁĆ & KREW";
        assertEquals("Np. Żółć \\& Krew", chain.apply(text));
        assertEquals(chain.apply(text), transformer.transform(text));
    }

    @Test
    void expandingBeforeCapitalizingCapitalizesEachExpandedWord() {
        Transformation lower = new LowerTransformation();
        Transformation expandFirst = new CapitalizeTransformation(new ExpandTransformation(lower));
        Transformation capitalizeFirst = new ExpandTransformation(new CapitalizeTransformation(lower));

        assertEquals("Na Przykład", expandFirst.apply("NP."));
        assertEquals("Na przykład", capitalizeFirst.apply("NP."));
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
