package kata.domainService;

import kata.domain.Match;

public interface ScoreCalculator {
    boolean when(Match match);

    String calculate(Match match);
}
