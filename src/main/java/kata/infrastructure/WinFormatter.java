package kata.infrastructure;

public class WinFormatter implements Formatter {
    @Override
    public String format(String... input) {
        return "Win for ".concat(input[0]);
    }
}
