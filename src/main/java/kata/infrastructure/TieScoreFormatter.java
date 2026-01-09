package kata.infrastructure;

import kata.domain.TennisPoint;

public class TieScoreFormatter implements ScoreFormatter {
    public String apply(String... values) {
        String value = values[0];

        if (TennisPoint.toEnum(value).equals(TennisPoint.FORTY)) {
            return "Deuce";
        }
        return String.format("%s-All", value);
    }
}
