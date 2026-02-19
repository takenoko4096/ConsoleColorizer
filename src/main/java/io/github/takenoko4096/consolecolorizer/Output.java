package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@NullMarked
public class Output {
    private final String text;

    @Nullable
    private Color textColor;

    @Nullable
    private Color backgroundColor;

    private final Set<Decoration> decorations = new HashSet<>();

    private final List<Output> children = new ArrayList<>();

    private Output(String text) {
        this.text = text;
    }

    private Output inheritedCopyOf(Output other) {
        final Output output = new Output(other.text);
        output.textColor = other.textColor == null ? textColor : other.textColor;
        output.backgroundColor = other.backgroundColor == null ? backgroundColor : other.backgroundColor;
        output.decorations.addAll(decorations);
        output.decorations.addAll(other.decorations);
        output.children.addAll(other.children);

        return output;
    }

    private String modifier() {
        final StringBuilder sb = new StringBuilder();

        if (textColor != null) {
            sb.append(textColor.textEscapeSequence());
        }

        if (backgroundColor != null) {
            sb.append(backgroundColor.backgroundEscapeSequence());
        }

        decorations.forEach(decoration -> sb.append(decoration.getEscapeSequence()));

        return sb.toString();
    }

    public Output textColor(Color color) {
        textColor = color;
        return this;
    }

    public Output backgroundColor(Color color) {
        backgroundColor = color;
        return this;
    }

    public Output textColor(Color.Ansi color) {
        textColor = color.getColor();
        return this;
    }

    public Output backgroundColor(Color.Ansi color) {
        backgroundColor = color.getColor();
        return this;
    }

    public Output textColor(Color.Adventure color) {
        textColor = color.getColor();
        return this;
    }

    public Output backgroundColor(Color.Adventure color) {
        backgroundColor = color.getColor();
        return this;
    }

    public Output decorate(Decoration decoration) {
        decorations.add(decoration);
        return this;
    }

    public Output append(Output other) {
        children.add(inheritedCopyOf(other));
        return this;
    }

    public Output appendNewLine() {
        return append(Output.text("\n"));
    }

    public String build() {
        final StringBuilder sb = new StringBuilder();

        sb.append(modifier()).append(text);

        if (children.isEmpty()) sb.append(END);
        else {
            children.stream().map(Output::build).forEach(string -> {
                sb.append(string);
                sb.append(END).append(modifier());
            });
            sb.append(END);
        }

        return sb.toString();
    }

    private static final String END = "\u001b[00m";

    public static Output text(String text) {
        return new Output(text);
    }

    public static Output empty() {
        return text("");
    }
}
