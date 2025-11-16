package kata;

public interface ScoreCalculator {
    boolean when(MatchScore matchScore);

    String apply(MatchScore matchScore);
}
