package kata.domain;

import kata.infrastructure.Formatter;

import java.util.Objects;

public class Player {
    private final String name;
    private final Score score;

    public Player(String name, Score score) {
        this.name = name;
        this.score = score;
    }

    public static Player newPlayer(String name) {
        return new Player(name, new Score(0));
    }

    public void point() {
        this.score.increase();
    }

    public boolean isTieThan(Player player2) {
        return score.equals(player2.score);
    }

    public boolean isAdvantage() {
        return score.isAdvantage();
    }

    public String tieResult(Formatter formatter) {
        return score.format(formatter);
    }

    public String advantageResult(Formatter formatter) {
        return formatter.format(name);
    }

    public String winResult(Formatter formatter) {
        return formatter.format(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    public int scoreDifferenceThan(Player other) {
        return score.calculateDifferenceThan(other.score);
    }

    public String formattedScore() {
        return score.formatValue();
    }
}
