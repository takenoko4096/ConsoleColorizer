package io.github.takenoko4096.consolecolorizer.section;

public final class TextElement extends Element<String> {
    TextElement(String value) {
        super(value);
    }

    @Override
    protected String build() {
        return value;
    }
}
