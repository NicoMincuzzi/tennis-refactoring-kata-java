package kata.domain;

import java.util.Objects;

public enum TennisPoint {
    LOVE(0, "Love"),
    FIFTEEN(1, "Fifteen"),
    THIRTY(2, "Thirty"),
    FORTY(3, "Forty");

    private final int value;
    private final String textValue;

    TennisPoint(int value, String textValue) {
        this.value = value;
        this.textValue = textValue;
    }

    public static String toText(int value) {
        for (TennisPoint tennisPoint : TennisPoint.values()) {
            if (tennisPoint.value == value) {
                return tennisPoint.textValue;
            }
        }
        return FORTY.textValue;
    }

    public static TennisPoint toEnum(String text) {
        for (TennisPoint tennisPoint : TennisPoint.values()) {
            if (Objects.equals(tennisPoint.textValue, text)) {
                return tennisPoint;
            }
        }
        throw new IllegalArgumentException("Illegal point value.");
    }
}
