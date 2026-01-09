package kata.domain;

public class Points {
    private static final int ADVANTAGE_THRESHOLD = 4;
    private final int value;

    public Points(int value) {
        this.value = value;
    }

    public static Points empty() {
        return new Points(0);
    }

    public int increasePoints() {
        return value + 1;
    }

    public boolean isGreaterThanFour() {
        return value >= ADVANTAGE_THRESHOLD;
    }

    public int getValue() {
        return value;
    }
}
