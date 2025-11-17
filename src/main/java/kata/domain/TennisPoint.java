package kata.domain;

public enum TennisPoint {
    LOVE("Love", 0),
    FIFTEEN("Fifteen", 1),
    THIRTY("Thirty", 2),
    FORTY("Forty", 3);

    private final String text;
    private final int numberOfPoints;

    TennisPoint(String text, int numberOfPoints) {
        this.text = text;
        this.numberOfPoints = numberOfPoints;
    }

    public String getText() {
        return text;
    }

    public static String getTextByNumberOfPoints(int currentPoint) {
        for (TennisPoint tennisPoint : TennisPoint.values()) {
            if (tennisPoint.numberOfPoints == currentPoint) {
                return tennisPoint.getText();
            }
        }
        return TennisPoint.FORTY.getText();
    }
}
