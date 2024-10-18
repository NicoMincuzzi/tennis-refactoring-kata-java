package kata.domain;

import kata.infrastructure.Formatter;

import java.util.Objects;

import static kata.domain.ScoreValue.formattedScore;

public class Score {
    private int value;

    public Score(int value) {
        this.value = value;
    }

    public void increase() {
        value += 1;
    }

    public String format(Formatter formatter) {
        return formatter.format(String.valueOf(value));
    }

    public boolean isAdvantage() {
        return value >= 4;
    }

    public int calculateDifferenceThan(Score score) {
        return value - score.value;
    }

    public String formatValue() {
        return formattedScore(value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Score score1 = (Score) o;
        return value == score1.value;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

}
