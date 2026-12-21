package io.github.takenoko4096.consolecolorizer.section;

import io.github.takenoko4096.consolecolorizer.Decoration;

public final class DecorationElement extends Element<Decoration> {
    DecorationElement(Decoration decoration) {
        super(decoration);
    }

    @Override
    protected String build() {
        return value.getEscapeSequence();
    }
}
