package kata;

public class AdvantageScoreFormatter {
    public String apply(String... values) {
        String value = values[0];

        return String.format("Advantage %s", value);
    }
}
