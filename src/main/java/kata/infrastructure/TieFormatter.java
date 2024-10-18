package kata.infrastructure;

import static kata.domain.ScoreValue.formattedScore;

public class TieFormatter implements Formatter {
    @Override
    public String format(String... input) {
        int numericValue = Integer.parseInt(input[0]);
        if (numericValue > 2) {
            return "Deuce";
        }

        String formattedScore = formattedScore(numericValue);
        return formattedScore.concat("-All");
    }
}
