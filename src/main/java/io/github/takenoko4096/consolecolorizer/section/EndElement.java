package io.github.takenoko4096.consolecolorizer.section;

public final class EndElement extends Element<Void> {
    private EndElement() {
        super(null);
    }

    @Override
    protected String build() {
        return ESCAPE_SEQUENCE;
    }

    private static final String ESCAPE_SEQUENCE =  "\u001b[00m";

    public static final EndElement END = new EndElement();
}
