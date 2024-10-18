package kata.infrastructure;

public class AdvantageFormatter implements Formatter {
    @Override
    public String format(String... input) {
        return "Advantage ".concat(input[0]);
    }
}
