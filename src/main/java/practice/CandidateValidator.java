package practice;

import model.Candidate;

import java.util.function.Predicate;

public class CandidateValidator implements Predicate<Candidate> {
    private static final int MIN_LIVING_PERIOD = 10;
    private static final int MIN_CANDIDATE_AGE = 35;
    private static final String LIVING_PERIOD_DIVIDER = "-";
    
    @Override
    public boolean test(Candidate candidate) {
        return candidate.getNationality().equals("Ukrainian") &&
                candidate.isAllowedToVote()
                && candidate.getAge() >= MIN_CANDIDATE_AGE
                && getLivingPeriod(candidate.getPeriodsInUkr()) >= MIN_LIVING_PERIOD;
    }
    
    private int getLivingPeriod(String period) {
        int startPeriod = Integer.parseInt(period.substring(0, period.indexOf(LIVING_PERIOD_DIVIDER)));
        int endPeriod = Integer.parseInt(period.substring(period.indexOf(LIVING_PERIOD_DIVIDER) + 1));
        
        return endPeriod - startPeriod;
    }
    
}
