package kata.domain;

import kata.infrastructure.ScoreFormatter;

import java.util.Objects;

public class Player {

    private final Name name;
    private Points points;

    public Player(Name name) {
        this.name = name;
        this.points = Points.empty();
    }

    public void increaseScore() {
        points = new Points(points.increasePoints());
    }

    public int currentPoints() {
        return points.getValue();
    }

    public String decorateNameBy(ScoreFormatter scoreFormatter) {
        return name.nameEnricherBy(scoreFormatter);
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
