package kata.infrastructure;

public class RegularScoreFormatter implements ScoreFormatter {
    public String apply(String... values) {
        String pointPlayer1 = values[0];
        String pointPlayer2 = values[1];

        return String.format("%s-%s", pointPlayer1, pointPlayer2);
    }
}
