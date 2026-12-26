package io.github.takenoko4096.consolecolorizer;

public enum Thickness implements Noneable<Thickness> {
    BOLD("\u001b[1m"),
    FAINT("\u001b[2m");

    private final String code;

    Thickness(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static final String CANCEL = "\u001b[22m";
}
