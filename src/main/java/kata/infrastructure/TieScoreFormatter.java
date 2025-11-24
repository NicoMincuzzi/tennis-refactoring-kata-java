package kata.infrastructure;

import kata.domain.Match;

import java.util.List;
import java.util.Objects;

import static kata.domain.TennisPoint.FORTY;

public class TieScoreFormatter {
    public String apply(Match match) {
        List<String> value = match.getScorePoints();

        if (Objects.equals(value.get(0), FORTY.getText())) {
            return "Deuce";
        }
        return String.format("%s-All", value.get(0));
    }
}
