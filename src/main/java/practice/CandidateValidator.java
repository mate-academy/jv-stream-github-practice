package practice;

import java.util.function.Predicate;
import model.Candidate;

public class CandidateValidator implements Predicate<Candidate> {
    private static final int MIN_AGE = 35;
    private static final String NATIONALITY_OK = "Ukrainian";
    private static final int MIN_PERIOD_IN_UKR = 10;

    @Override
    public boolean test(Candidate candidate) {
        String[] periodYear = candidate.getPeriodsInUkr().split("-");
        int periodInUkr = Integer.parseInt(periodYear[1]) - Integer.parseInt(periodYear[0]);
        return candidate.getAge() >= MIN_AGE && candidate.isAllowedToVote()
                && candidate.getNationality().equals(NATIONALITY_OK)
                && periodInUkr >= MIN_PERIOD_IN_UKR;
    }
    //write your code here

}
