package kata.domain;

import static java.util.Arrays.stream;

public class Score {
    private int score;

    public Score(int score) {
        this.score = score;
    }

    public enum ScoreValue {
        LOVE(0, "Love"),
        FIFTEEN(1, "Fifteen"),
        THIRTY(2, "Thirty"),
        FORTY(3, "Forty");

        private final int value;
        private final String formattedValue;

        ScoreValue(int value, String formattedValue) {
            this.value = value;
            this.formattedValue = formattedValue;
        }

        public static String formattedScore(int score) {
            return stream(values())
                    .filter(it -> it.value == score)
                    .findFirst()
                    .map(it -> it.formattedValue).orElse("");
        }
    }
}
