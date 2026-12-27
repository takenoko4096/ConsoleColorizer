package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.NullMarked;

@NullMarked
public enum Decoration {
    ITALIC("\u001b[3m", "\u001b[23m"),

    UNDERLINED("\u001b[4m", "\u001b[24m"),

    HIDDEN("\u001b[8m", "\u001b[28m"),

    INVERTED("\u001b[7m", "\u001b[27m"),

    STRIKETHROUGH("\u001b[9m", "\u001b[29m");

    private final String applier;

    private final String canceler;

    Decoration(String applier, String canceler) {
        this.applier = applier;
        this.canceler = canceler;
    }

    public String getApplierCode() {
        return applier;
    }

    public String getCancelerCode() {
        return canceler;
    }
}
