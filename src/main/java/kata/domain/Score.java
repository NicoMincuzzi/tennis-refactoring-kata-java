package kata.domain;

import java.util.List;
import java.util.stream.Collectors;

public class Score {

    private final List<Points> pointsList;

    public Score(List<Points> pointsList) {
        this.pointsList = pointsList;
    }

    public List<String> getScoreToText() {
        return pointsList.stream()
                .map(Points::getValue)
                .map(PointEnum::from)
                .collect(Collectors.toList());
    }
}
