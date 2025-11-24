package kata.domain;

import java.util.List;

public class Score {
    private final Points points;

    public Score(Points points) {
        this.points = points;
    }

    public static Score initializeMatchScore() {
        return new Score(Points.resetPoints());
    }

    public boolean isTie() {
        return points.areEqual();
    }

    public boolean isAdvantage() {
        return points.areOverAdvantagePointThreshold();
    }

    public boolean isRegular() {
        return !isTie() && !isAdvantage();
    }

    public List<String> getCurrentPoints() {
        return points.getPointToLabel();
    }
}
