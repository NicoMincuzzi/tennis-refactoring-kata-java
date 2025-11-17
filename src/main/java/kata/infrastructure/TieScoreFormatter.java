package kata.infrastructure;

import kata.domain.TennisPoint;

public class TieScoreFormatter implements ScoreFormatter {
    public String apply(String... values) {
        String value = values[0];

        if (value.equals(TennisPoint.FORTY.getText())) {
            return "Deuce";
        }
        return String.format("%s-All", value);
    }
}
