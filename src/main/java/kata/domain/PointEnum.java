package kata.domain;

public enum PointEnum {
    LOVE(0, "Love"),
    FIFTEEN(1, "Fifteen"),
    THIRTY(2, "Thirty"),
    FORTY(3, "Forty");

    private final int value;
    private final String textValue;

    PointEnum(int value, String textValue) {
        this.value = value;
        this.textValue = textValue;
    }

    public static String from(int value) {
        for (PointEnum pointEnum : PointEnum.values()) {
            if (pointEnum.value == value) {
                return pointEnum.textValue;
            }
        }
        throw new IllegalArgumentException("Illegal point value.");
    }
}
