package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AbbreviateTransformationTest {

    private final Transformation transformation = new AbbreviateTransformation(new IdentityTransformation());

    @Test
    void abbreviatesExpressionFromUserStory() {
        assertEquals("Pieczywo to np. chleb i bułki",
                transformation.apply("Pieczywo to na przykład chleb i bułki"));
    }

    @ParameterizedTest
    @CsvSource({
            "na przykład, np.",
            "między innymi, m.in.",
            "i tym podobne, itp.",
            "i tak dalej, itd.",
            "to znaczy, tzn."
    })
    void abbreviatesEveryPredefinedExpression(String expression, String abbreviation) {
        assertEquals("x " + abbreviation + " y", transformation.apply("x " + expression + " y"));
    }

    @ParameterizedTest
    @CsvSource({
            "mamy NA PRZYKŁAD to, mamy NP. to",
            "mamy na Przykład to, mamy np. to",
            "mamy nA pRZYKŁAD to, mamy np. to",
            "Na przykład to, Np. to",
            "MIĘDZY INNYMI to, M.IN. to",
            "Między innymi to, M.in. to"
    })
    void ignoresCaseWhenMatchingAndKeepsCaseOfFirstLetter(String input, String expected) {
        assertEquals(expected, transformation.apply(input));
    }

    @Test
    void abbreviatesEveryOccurrence() {
        assertEquals("np. jabłka, np. gruszki, m.in. śliwki",
                transformation.apply("na przykład jabłka, na przykład gruszki, między innymi śliwki"));
    }

    @Test
    void matchesAcrossMultipleWhitespaces() {
        assertEquals("a np. b", transformation.apply("a na   przykład b"));
        assertEquals("a np. b", transformation.apply("a na\nprzykład b"));
    }

    @Test
    void doesNotAbbreviatePartsOfOtherWords() {
        String text = "za przykładem, ona przykładnie, i tak dalekie";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void doesNotDuplicatePeriodAtEndOfSentence() {
        assertEquals("Owoce, warzywa itd. Koniec.",
                transformation.apply("Owoce, warzywa i tak dalej. Koniec."));
    }

    @Test
    void keepsPunctuationAfterExpression() {
        assertEquals("Jabłka, gruszki itp., a także śliwki",
                transformation.apply("Jabłka, gruszki i tym podobne, a także śliwki"));
    }

    @Test
    void leavesTextWithoutExpressionsUnchanged() {
        assertEquals("Zwykły tekst bez wyrażeń", transformation.apply("Zwykły tekst bez wyrażeń"));
    }

    @Test
    void handlesEmptyAndNullText() {
        assertEquals("", transformation.apply(""));
        assertNull(transformation.apply(null));
    }

    @Test
    void isAvailableInTextTransformerAsAbbreviate() {
        TextTransformer transformer = new TextTransformer(new String[]{"abbreviate"});
        assertEquals("Pieczywo to np. chleb i bułki",
                transformer.transform("Pieczywo to na przykład chleb i bułki"));
    }
}
