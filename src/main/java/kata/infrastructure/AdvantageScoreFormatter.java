package kata.infrastructure;

import kata.domain.Match;

public class AdvantageScoreFormatter {
    public String apply(Match match) {
        String value = match.getPlayerInAdvantage();

        return String.format("Advantage %s", value);
    }
}
