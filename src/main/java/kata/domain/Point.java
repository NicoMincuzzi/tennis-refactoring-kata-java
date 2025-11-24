package kata.domain;

import java.util.Objects;

public class Point {
    public final int value;

    public Point(int value) {
        this.value = value;
    }

    public static Point zero() {
        return new Point(0);
    }

    public int getValue() {
        return value;
    }

    public boolean hasDifferenceEqualTo(Point point, int thresholdValue) {
        return this.value - point.getValue() == thresholdValue;
    }
    public boolean isEqualsTo(Point point, int thresholdValue) {
        return Math.abs(this.value - point.getValue()) == thresholdValue;
    }

    public boolean isGreaterOrEqualsTo(Point point, int thresholdValue) {
        return this.value - point.getValue() >= thresholdValue;
    }

    public boolean isGreaterThan(Point threshold) {
        return this.value >= threshold.getValue();
    }

    public Point increase() {
        int newValue = value + 1;

        return new Point(newValue);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return value == point.value;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

}
