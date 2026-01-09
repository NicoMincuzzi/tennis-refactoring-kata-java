package kata.domain;

import kata.infrastructure.ScoreFormatter;

import java.util.Objects;

public class Name {
    private final String value;

    public Name(String value) {
        this.value = value;
    }

    public String nameEnricherBy(ScoreFormatter scoreFormatter) {
        return scoreFormatter.apply(value);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Name name = (Name) o;
        return Objects.equals(value, name.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
