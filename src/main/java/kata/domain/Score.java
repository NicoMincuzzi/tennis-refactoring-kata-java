package kata.domain;

import java.util.List;
import java.util.stream.Collectors;

public class Score {

    private final List<Points> pointsList;

    public Score(List<Points> pointsList) {
        this.pointsList = pointsList;
    }

    public String getScorePlayer1() {
        return getScoreToText().get(0);
    }

    public String getScorePlayer2() {
        return getScoreToText().get(1);
    }

    private List<String> getScoreToText() {
        return pointsList.stream()
                .map(Points::getValue)
                .map(TennisPoint::toText)
                .collect(Collectors.toList());
    }

}
