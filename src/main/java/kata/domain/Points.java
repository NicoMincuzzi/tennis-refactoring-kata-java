package kata.domain;

import java.util.List;

import static java.util.stream.Collectors.toList;

public class Points {
    private static final int ADVANTAGE_POINT_THRESHOLD = 4;
    private final List<Point> pointList;

    public Points(List<Point> pointList) {
        this.pointList = pointList;
    }

    public static Points resetPoints() {
        return new Points(List.of(Point.zero(), Point.zero()));
    }

    public boolean areEqual() {
        return pointList.stream().distinct().count() <= 1;
    }

    public boolean areOverAdvantagePointThreshold() {
        Point advantagePointThreshold = new Point(ADVANTAGE_POINT_THRESHOLD);

        return pointList.stream()
                .anyMatch(point -> point.isGreaterThan(advantagePointThreshold));
    }

    public List<String> getPointToLabel() {
        return pointList.stream()
                .map(point -> TennisPoint.getTextByNumberOfPoints(point.value))
                .distinct()
                .collect(toList());
    }
}
