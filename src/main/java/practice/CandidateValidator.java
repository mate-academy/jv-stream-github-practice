package practice;

import model.Candidate;

import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class CandidateValidator implements Predicate<Candidate> {
    private static final int AGE_THRESHOLD = 35;
    private static final int MIN_YEARS_IN_UKRAINE = 10;
    private static final String NATIONALITY = "Ukrainian";

    @Override
    public boolean test(Candidate candidate) {
        return candidate.getAge() >= AGE_THRESHOLD
                && candidate.isAllowedToVote()
                && NATIONALITY.equals(candidate.getNationality())
                && getYearsInUkraine(candidate.getPeriodsInUkr()) >= MIN_YEARS_IN_UKRAINE;
    }

    private long getYearsInUkraine(String periods) {
        if (periods == null || periods.isBlank()) {
            return 0;
        }

        return Arrays.stream(periods.split(","))
                .map(String::trim)
                .filter(period -> period.matches("\\d{4}\\s*-\\s*\\d{4}"))
                .map(period -> period.split("-"))
                .flatMapToInt(years -> IntStream.range(
                        Integer.parseInt(years[0].trim()),
                        Integer.parseInt(years[1].trim())))
                .distinct()
                .count();
    }
}