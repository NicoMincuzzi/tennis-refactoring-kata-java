package kata.domain_service;

import kata.domain.Match;

public interface ScoreCalculator {
    boolean when(Match match);

    String apply(Match match);
}
