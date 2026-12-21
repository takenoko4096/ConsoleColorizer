package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.NullMarked;

@NullMarked
public enum Decoration {
    BOLD("\u001b[1m"),

    FINE("\u001b[2m"),

    ITALIC("\u001b[3m"),

    UNDERLINED("\u001b[4m"),

    BRINK("\u001b[5m"),

    FAST_BRINK("\u001b[6m"),

    HIDDEN("\u001b[8m");

    private final String escapeSequence;

    Decoration(String escapeSequence) {
        this.escapeSequence = escapeSequence;
    }

    public String getEscapeSequence() {
        return escapeSequence;
    }
}
