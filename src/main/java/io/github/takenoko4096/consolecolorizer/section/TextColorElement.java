package io.github.takenoko4096.consolecolorizer.section;

import io.github.takenoko4096.consolecolorizer.Color;

public final class TextColorElement extends Element<Color> {
    TextColorElement(Color color) {
        super(color);
    }

    @Override
    protected String build() {
        return value.getTextEscapeSequence();
    }
}
