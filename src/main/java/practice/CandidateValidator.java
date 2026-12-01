package practice;

import java.util.function.Predicate;
import model.Candidate;

public class CandidateValidator implements Predicate<Candidate> {
    private static final int MIN_AGE = 35;
    private static final int MIN_YEARS_LIVED_IN_UKRAINE = 10;
    private static final String REQUIRED_NATIONALITY = "Ukrainian";

    /**
     * Your help with a election is needed. Given list of candidates, where each element
     * has Candidate.class type.
     * Check which candidates are eligible to apply for president position and return their
     * names sorted alphabetically.
     * The requirements are: person should be older than 35 years, should be allowed to vote,
     * have nationality - 'Ukrainian'
     * and live in Ukraine for 10 years. For the last requirement use field periodsInUkr,
     * which has following view: "2002-2015"
     * We want to reuse our validation in future, so let's write our own impl of Predicate
     * parametrized with Candidate in CandidateValidator.
     */
    @Override
    public boolean test(Candidate candidate) {
        if (candidate.getAge() >= MIN_AGE && candidate.isAllowedToVote()
                && candidate.getNationality().equals(REQUIRED_NATIONALITY)
                && livedForTenYears(candidate)) {
            return true;
        }
        return false;
    }

    private boolean livedForTenYears(Candidate candidate) {
        String period = candidate.getPeriodsInUkr();
        String[] parsed = period.split("-");
        int nbOfYears = Integer.valueOf(parsed[1]) - Integer.valueOf(parsed[0]);
        if (nbOfYears >= MIN_YEARS_LIVED_IN_UKRAINE) {
            return true;
        }
        return false;
    }
}

