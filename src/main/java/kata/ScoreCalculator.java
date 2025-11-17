package kata;

public interface ScoreCalculator {
    boolean when(Match match);

    String apply(Match match);
}
