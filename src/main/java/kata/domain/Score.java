package kata.domain;

public class Score {

    public static final int ADVANTAGE_POINT_THRESHOLD = 4;

    public boolean isTie(int pointPlayer1, int pointPlayer2) {
        return pointPlayer1 == pointPlayer2;
    }

    public boolean isAdvantage(int pointPlayer1, int pointPlayer2) {
        return pointPlayer1 >= ADVANTAGE_POINT_THRESHOLD || pointPlayer2 >= 4;
    }

    public boolean isRegular(int pointPlayer1, int pointPlayer2) {
        return !isTie(pointPlayer1, pointPlayer2)
                && !isAdvantage(pointPlayer1, pointPlayer2);
    }
}
