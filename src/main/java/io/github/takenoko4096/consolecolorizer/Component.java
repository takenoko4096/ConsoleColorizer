package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.Nullable;

import java.util.*;

public class Component {
    private final String text;

    @Nullable
    private IColor foreground;

    @Nullable
    private IColor background;

    @Nullable
    private Thickness thickness;

    @Nullable
    private Brink brink;

    private final Set<Decoration> decorations = new HashSet<>();

    private final List<Component> children = new ArrayList<>();

    private Component(String text) {
        this.text = text;
    }

    public Component(Component component) {
        this(component.text);
        foreground = component.foreground == null ? foreground : component.foreground;
        background = component.background == null ? background : component.background;
        thickness = component.thickness == null ? thickness : component.thickness;
        brink = component.brink == null ? brink : component.brink;
        decorations.addAll(component.decorations);
        children.addAll(component.children);
    }

    private String getModifier() {
        final StringBuilder sb = new StringBuilder();

        if (foreground != null) {
            sb.append(foreground.getForegroundCode());
        }

        if (background != null) {
            sb.append(background.getBackgroundCode());
        }

        if (thickness != null) {
            sb.append(thickness.getCode());
        }

        if (brink != null) {
            sb.append(brink.getCode());
        }

        decorations.forEach(decoration -> sb.append(decoration.getApplierCode()));

        return sb.toString();
    }

    public Component foreground(IColor color) {
        foreground = color;
        return this;
    }

    public Component background(IColor color) {
        background = color;
        return this;
    }

    public Component decorate(Decoration decoration) {
        decorations.add(decoration);
        return this;
    }

    public Component append(Component other) {
        children.add(new Component(other));
        return this;
    }

    public Component appendNewLine() {
        return append(Component.text("\n"));
    }

    public String build() {
        final StringBuilder sb = new StringBuilder();

        final String modifier = getModifier();

        sb.append(modifier).append(text);

        children.stream()
            .map(Component::build)
            .forEach(string -> {
                sb.append(string);
                sb.append(END).append(modifier);
            });

        sb.append(END);

        return sb.toString();
    }

    @Override
    public String toString() {
        return build();
    }

    public static final String END = "\u001b[00m";

    public static Component empty() {
        return new Component("");
    }

    public static Component text(char c) {
        return new Component(String.valueOf(c));
    }

    public static Component text(String text) {
        return new Component(text);
    }
}
