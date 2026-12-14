package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class RemoveDuplicatesTransformationTest {

    private final RemoveDuplicatesTransformation transformation = new RemoveDuplicatesTransformation();

    @Test
    void removesDuplicateFromIssueExample() {
        assertEquals("To jest przykładowy tekst", transformation.apply("To jest jest przykładowy tekst"));
    }

    @Test
    void removesMoreThanTwoRepetitions() {
        assertEquals("To jest tekst", transformation.apply("To jest jest jest jest tekst"));
    }

    @Test
    void removesEveryGroupOfRepetitions() {
        assertEquals("Ala ma kota", transformation.apply("Ala Ala ma ma kota kota"));
    }

    @ParameterizedTest
    @CsvSource({
            "'To Jest jest tekst', 'To Jest tekst'",
            "'TO JEST jest tekst', 'TO JEST tekst'",
            "'żółć ŻÓŁĆ', 'żółć'"
    })
    void ignoresCaseAndKeepsFirstOccurrence(String input, String expected) {
        assertEquals(expected, transformation.apply(input));
    }

    @Test
    void matchesAcrossAnyWhitespace() {
        assertEquals("a jest b", transformation.apply("a jest   jest b"));
        assertEquals("a jest b", transformation.apply("a jest\tjest\njest b"));
    }

    @Test
    void keepsPunctuationAfterLastRepetition() {
        assertEquals("Koniec tekstu.", transformation.apply("Koniec tekstu tekstu."));
        assertEquals("Jabłka, gruszki", transformation.apply("Jabłka jabłka, gruszki"));
    }

    @Test
    void doesNotRemoveWordsSeparatedByPunctuation() {
        String text = "Nie, nie. Tak; tak";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void doesNotRemoveWordsThatOnlyShareAPrefixOrSuffix() {
        String text = "kot kotek, dom wdom, to tom";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void doesNotRemoveNonAdjacentRepetitions() {
        String text = "jest to jest";
        assertEquals(text, transformation.apply(text));
    }

    @Test
    void leavesTextWithoutDuplicatesUnchanged() {
        assertEquals("Zwykły tekst bez powtórzeń", transformation.apply("Zwykły tekst bez powtórzeń"));
    }

    @Test
    void handlesEmptyAndNullText() {
        assertEquals("", transformation.apply(""));
        assertNull(transformation.apply(null));
    }

    @Test
    void isAvailableInTextTransformerAsRemoveDuplicates() {
        TextTransformer transformer = new TextTransformer(new String[]{"removeduplicates"});
        assertEquals("To jest przykładowy tekst", transformer.transform("To jest jest przykładowy tekst"));
    }

    @Test
    void worksInSequenceWithOtherTransformations() {
        TextTransformer transformer = new TextTransformer(new String[]{"removeduplicates,upper"});
        assertEquals("TO JEST TEKST", transformer.transform("To jest Jest tekst"));
    }
}
