package io.github.takenoko4096.consolecolorizer;

public enum Brink implements Noneable<Brink> {
    NORMAL("\u001b[5m"),
    FAST("\u001b[6m");

    private final String code;

    Brink(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static final String CANCEL = "\u001b[25m";
}
