package kata.domain;

public class Points {
    private int value;

    public Points(int value) {
        this.value = value;
    }

    public static Points empty() {
        return new Points(0);
    }

    public int increasePoints() {
        return value + 1;
    }

    public int getValue() {
        return value;
    }
}
