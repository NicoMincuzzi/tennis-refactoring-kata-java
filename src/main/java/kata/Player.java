package kata;

import java.util.Objects;

public class Player {
    private final String name;
    private final Score score;

    public Player(String name) {
        this.name = name;
        this.score = Score.empty();
    }

    public void increaseScore() {
        score.increase();
    }

    public String getName() {
        return name;
    }

    public Score getScore() {
        return score;
    }

    public int getScoreValue() {
        return score.getValue();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
