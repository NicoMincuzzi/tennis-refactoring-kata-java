package kata.infrastructure;

import kata.domain.Match;

import java.util.List;

public class RegularScoreFormatter {
    public String apply(Match match) {
        List<String> currentPoints = match.getScorePoints();
        String pointPlayer1 = currentPoints.get(0);
        String pointPlayer2 = currentPoints.get(1);

        return String.format("%s-%s", pointPlayer1, pointPlayer2);
    }
}
