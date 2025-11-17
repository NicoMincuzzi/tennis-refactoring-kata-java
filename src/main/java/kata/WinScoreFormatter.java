package kata;

public class WinScoreFormatter {
    public String apply(String... values) {
        String value = values[0];

        return String.format("Win for %s", value);
    }
}
