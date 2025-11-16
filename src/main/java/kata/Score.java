package kata;

public class Score {
    private int value;

    public Score(int value) {
        this.value = value;
    }

    public static Score empty() {
        return new Score(0);
    }

    public int getValue() {
        return value;
    }

    public void increase() {
        value++;
    }
}
