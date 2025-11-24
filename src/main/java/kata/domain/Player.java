package kata.domain;

import java.util.Objects;

public class Player {
    private final Name name;
    private Point point;

    public Player(Name name) {
        this.name = name;
        this.point = Point.zero();
    }

    public String getNameToString() {
        return name.getValue();
    }

    public Point getPoint() {
        return point;
    }

    public Point increasePoint() {
        Point updatedPoint = point.increase();
        point = updatedPoint;

        return updatedPoint;
    }

    public boolean hasOnePointDifferenceWith(Player opponent) {
        return point.isEqualsTo(opponent.getPoint(), 1);
    }

    public boolean isAheadByOnePointThan(Player opponent) {
        return point.hasDifferenceEqualTo(opponent.getPoint(), 1);
    }

    public boolean isAheadByTwoPointThan(Player opponent) {
        return point.isGreaterOrEqualsTo(opponent.getPoint(), 2);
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
