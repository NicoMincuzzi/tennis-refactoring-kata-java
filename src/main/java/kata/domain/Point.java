package kata.domain;

public class Point {
    private int value;

    public Point(int value) {
        this.value = value;
    }

    public static Point empty() {
        return new Point(0);
    }

    public int getValue() {
        return value;
    }

    public void increase() {
        value++;
    }
}
