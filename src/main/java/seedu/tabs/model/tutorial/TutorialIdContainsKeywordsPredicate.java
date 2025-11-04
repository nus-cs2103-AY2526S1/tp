package seedu.tabs.model.tutorial;

import java.util.List;
import java.util.function.Predicate;

import seedu.tabs.commons.util.ToStringBuilder;

/**
 * Tests that a {@code Tutorial}'s {@code id} matches any of the keywords given.
 */
public class TutorialIdContainsKeywordsPredicate implements Predicate<Tutorial> {
    private final List<String> keywords;

    public TutorialIdContainsKeywordsPredicate(List<String> keywords) {
        this.keywords = keywords;
    }

    @Override
    public boolean test(Tutorial aTutorial) {
        return keywords.stream().anyMatch(keyword -> aTutorial.getTutorialId().id
                        .toLowerCase()
                        .contains(keyword.toLowerCase()));
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }

        // instanceof handles nulls
        if (!(other instanceof TutorialIdContainsKeywordsPredicate)) {
            return false;
        }

        TutorialIdContainsKeywordsPredicate otherTutorialIdContainsKeywordsPredicate =
                (TutorialIdContainsKeywordsPredicate) other;
        return keywords.equals(otherTutorialIdContainsKeywordsPredicate.keywords);
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this).add("keywords", keywords).toString();
    }
}
