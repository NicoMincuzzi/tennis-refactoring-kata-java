package kata.infrastructure;

public class MatchResultFormatter implements Formatter {
    @Override
    public String format(String... input) {
        return input[0].concat("-").concat(input[1]);
    }
}
