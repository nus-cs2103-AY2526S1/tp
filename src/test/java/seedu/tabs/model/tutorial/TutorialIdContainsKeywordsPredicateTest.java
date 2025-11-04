package seedu.tabs.model.tutorial;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

import seedu.tabs.testutil.TutorialBuilder;

public class TutorialIdContainsKeywordsPredicateTest {

    @Test
    public void equals() {
        List<String> firstPredicateKeywordList = Collections.singletonList("first");
        List<String> secondPredicateKeywordList = Arrays.asList("first", "second");

        TutorialIdContainsKeywordsPredicate firstPredicate =
                new TutorialIdContainsKeywordsPredicate(firstPredicateKeywordList);
        TutorialIdContainsKeywordsPredicate secondPredicate =
                new TutorialIdContainsKeywordsPredicate(secondPredicateKeywordList);

        // same object -> returns true
        assertTrue(firstPredicate.equals(firstPredicate));

        // same values -> returns true
        TutorialIdContainsKeywordsPredicate firstPredicateCopy =
                new TutorialIdContainsKeywordsPredicate(firstPredicateKeywordList);
        assertTrue(firstPredicate.equals(firstPredicateCopy));

        // different types -> returns false
        assertFalse(firstPredicate.equals(1));

        // null -> returns false
        assertFalse(firstPredicate.equals(null));

        // different tutorial -> returns false
        assertFalse(firstPredicate.equals(secondPredicate));
    }

    @Test
    public void test_idContainsKeywords_returnsTrue() {
        // One keyword matches Tutorial ID
        TutorialIdContainsKeywordsPredicate predicate =
                new TutorialIdContainsKeywordsPredicate(Collections.singletonList("T09"));
        assertTrue(predicate.test(new TutorialBuilder().withId("T09").withModuleCode("CS2103T").build()));

        // Multiple keywords, one matching Tutorial ID
        predicate = new TutorialIdContainsKeywordsPredicate(Arrays.asList("T456", "T09"));
        assertTrue(predicate.test(new TutorialBuilder().withId("T09").withModuleCode("CS2103T").build()));

        // Mixed-case keywords match (Tutorial ID is T09)
        predicate = new TutorialIdContainsKeywordsPredicate(Arrays.asList("t09", "t456"));
        assertTrue(predicate.test(new TutorialBuilder().withId("T09").withModuleCode("CS2103T").build()));

        // Match part of the ID
        predicate = new TutorialIdContainsKeywordsPredicate(Collections.singletonList("0"));
        assertTrue(predicate.test(new TutorialBuilder().withId("T09").withModuleCode("CS2103T").build()));
    }

    @Test
    public void test_idDoesNotContainKeywords_returnsFalse() {
        // Zero keywords
        TutorialIdContainsKeywordsPredicate predicate =
                new TutorialIdContainsKeywordsPredicate(Collections.emptyList());
        assertFalse(predicate.test(new TutorialBuilder().withId("T09").withModuleCode("CS2103T").build()));

        // Non-matching keyword
        predicate = new TutorialIdContainsKeywordsPredicate(Arrays.asList("ZZZ", "X999"));
        assertFalse(predicate.test(new TutorialBuilder().withId("T09").withModuleCode("CS2103T").build()));

        // Keyword matches Module Code but NOT Tutorial ID (ID is T09)
        predicate = new TutorialIdContainsKeywordsPredicate(Collections.singletonList("CS2103T"));
        assertFalse(predicate.test(new TutorialBuilder().withId("T09").withModuleCode("CS2103T").build()));

        // Keywords match other non-searched fields (e.g., date)
        predicate = new TutorialIdContainsKeywordsPredicate(Arrays.asList("2025-01-15", "Main", "Street"));
        assertFalse(predicate.test(new TutorialBuilder().withId("T09").withModuleCode("CS2103T")
                .withDate("2025-01-15").build()));
    }

    @Test
    public void toStringMethod() {
        List<String> keywords = List.of("keyword1", "keyword2");
        TutorialIdContainsKeywordsPredicate predicate = new TutorialIdContainsKeywordsPredicate(keywords);

        String expected = TutorialIdContainsKeywordsPredicate.class.getCanonicalName() + "{keywords=" + keywords + "}";
        assertEquals(expected, predicate.toString());
    }
}
