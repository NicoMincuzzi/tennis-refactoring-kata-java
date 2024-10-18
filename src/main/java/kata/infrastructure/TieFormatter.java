package kata.infrastructure;

import static kata.domain.ScoreValue.formattedScore;
import static kata.domain.ScoreValue.isForty;

public class TieFormatter implements Formatter {
    @Override
    public String format(String... input) {
        int numericValue = Integer.parseInt(input[0]);
        if (isForty(numericValue)) {
            return "Deuce";
        }

        String formattedScore = formattedScore(numericValue);
        return formattedScore.concat("-All");
    }
}
