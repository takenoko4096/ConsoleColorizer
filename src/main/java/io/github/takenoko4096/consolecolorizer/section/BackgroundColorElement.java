package io.github.takenoko4096.consolecolorizer.section;

import io.github.takenoko4096.consolecolorizer.Color;

public final class BackgroundColorElement extends Element<Color> {
    BackgroundColorElement(Color value) {
        super(value);
    }

    @Override
    protected String build() {
        return value.getBackgroundEscapeSequence();
    }
}
