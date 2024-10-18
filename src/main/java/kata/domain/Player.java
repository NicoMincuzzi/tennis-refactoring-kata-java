package kata.domain;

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
}
