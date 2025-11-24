package kata.infrastructure;

import kata.domain.Match;

public class WinScoreFormatter {
    public String apply(Match match) {
        String value = match.getSetWinningPlayer();

        return String.format("Win for %s", value);
    }
}
