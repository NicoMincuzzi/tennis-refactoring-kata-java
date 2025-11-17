package kata.domain;

import java.util.Objects;

public class Player {
    private final String name;
    private final Point point;

    public Player(String name) {
        this.name = name;
        this.point = Point.empty();
    }

    public void increasePoint() {
        point.increase();
    }

    public String getName() {
        return name;
    }

    public Point getScore() {
        return point;
    }

    public int getPoints() {
        return point.getValue();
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
