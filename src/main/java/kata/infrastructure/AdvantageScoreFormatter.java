package kata.infrastructure;

public class AdvantageScoreFormatter implements ScoreFormatter {
    @Override
    public String apply(String... values) {
        String value = values[0];

        return String.format("Advantage %s", value);
    }
}
