package constants;

public enum Color {
    BLACK,
    GREY;

    public static Color fromString(String color) {
        try {
            return Color.valueOf(color.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}