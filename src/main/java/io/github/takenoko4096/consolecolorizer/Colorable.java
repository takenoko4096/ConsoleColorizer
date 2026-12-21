package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.*;

@NullMarked
public class Colorable {
    private final String text;

    @Nullable
    private Color textColor;

    @Nullable
    private Color backgroundColor;

    private final Set<Decoration> decorations = new HashSet<>();

    private final List<Colorable> children = new ArrayList<>();

    private Colorable(String text) {
        this.text = text;
    }

    public Colorable(Colorable colorable) {
        this(colorable.text);
        textColor = colorable.textColor == null ? textColor : colorable.textColor;
        backgroundColor = colorable.backgroundColor == null ? backgroundColor : colorable.backgroundColor;
        decorations.addAll(colorable.decorations);
        decorations.addAll(colorable.decorations);
        children.addAll(colorable.children);
    }

    private String getModifier() {
        final StringBuilder sb = new StringBuilder();

        if (textColor != null) {
            sb.append(textColor.getTextEscapeSequence());
        }

        if (backgroundColor != null) {
            sb.append(backgroundColor.getBackgroundEscapeSequence());
        }

        decorations.forEach(decoration -> sb.append(decoration.getEscapeSequence()));

        return sb.toString();
    }

    public Colorable textColor(Color color) {
        textColor = color;
        return this;
    }

    public Colorable backgroundColor(Color color) {
        backgroundColor = color;
        return this;
    }

    public Colorable textColor(Color.Ansi color) {
        textColor = color.getColor();
        return this;
    }

    public Colorable backgroundColor(Color.Ansi color) {
        backgroundColor = color.getColor();
        return this;
    }

    public Colorable textColor(Color.Adventure color) {
        textColor = color.getColor();
        return this;
    }

    public Colorable backgroundColor(Color.Adventure color) {
        backgroundColor = color.getColor();
        return this;
    }

    public Colorable decorate(Decoration decoration) {
        decorations.add(decoration);
        return this;
    }

    public Colorable append(Colorable other) {
        children.add(new Colorable(other));
        return this;
    }

    public Colorable appendNewLine() {
        return append(Colorable.of("\n"));
    }

    public String build() {
        final StringBuilder sb = new StringBuilder();

        final String modifier = getModifier();

        sb.append(modifier).append(text);

        children.stream()
            .map(Colorable::build)
            .forEach(string -> {
                sb.append(string);
                sb.append(END).append(modifier);
            });

        sb.append(END);

        return sb.toString();
    }

    private static final String END = "\u001b[00m";

    public static Colorable of(String text) {
        return new Colorable(text);
    }

    public static Colorable of(char x) {
        return new Colorable(String.valueOf(x));
    }

    public static Colorable empty() {
        return of("");
    }
}
