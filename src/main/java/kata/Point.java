package kata;

public enum Point {
    LOVE("Love", 0),
    FIFTEEN("Fifteen", 1),
    THIRTY("Thirty", 2),
    FORTY("Forty", 3);

    private final String text;
    private final int numberOfPoints;

    Point(String text, int numberOfPoints) {
        this.text = text;
        this.numberOfPoints = numberOfPoints;
    }

    public String getText() {
        return text;
    }

    public int getTextByNumberOfPoints() {
        return numberOfPoints;
    }

    public static String getTextByNumberOfPoints(int currentPoint) {
        for (Point point : Point.values()) {
            if (point.numberOfPoints == currentPoint) {
                return point.getText();
            }
        }
        return Point.FORTY.getText();
    }
}
