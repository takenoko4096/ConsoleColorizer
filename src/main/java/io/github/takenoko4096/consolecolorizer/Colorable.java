package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.regex.Pattern;

public class Colorable {
    @Nullable
    private IColor foreground = null;

    @Nullable
    private IColor background = null;

    @Nullable
    private Thickness thickness = null;

    @Nullable
    private Brink brink = null;

    private final Set<Decoration> decorations = EnumSet.noneOf(Decoration.class);

    @Nullable
    private final Colorable parent;

    private final StringBuilder full;

    private Colorable(@Nullable Colorable parent, StringBuilder full) {
        this.parent = parent;
        this.full = full;
    }

    public Colorable() {
        this(null, new StringBuilder());
    }

    public @Nullable IColor getForeground(boolean inContext) {
        if (!inContext && foreground == null && parent != null) {
            return parent.getForeground(false);
        }

        return foreground;
    }

    public void setForeground(@Nullable IColor color) {
        this.foreground = color;
        if (color == null) {
            full.append(Color.CANCEL_FOREGROUND);
        }
        else {
            full.append(color.getForegroundCode());
        }
    }

    public @Nullable IColor getBackground(boolean inContext) {
        if (!inContext && background == null && parent != null) {
            return parent.getBackground(false);
        }

        return background;
    }

    public void setBackground(@Nullable IColor color) {
        this.background = color;
        if (color == null) {
            full.append(Color.CANCEL_BACKGROUND);
        }
        else {
            full.append(color.getBackgroundCode());
        }
    }

    public @Nullable Thickness getThickness(boolean inContext) {
        if (!inContext && thickness == null && parent != null) {
            return parent.getThickness(false);
        }

        return thickness;
    }

    public void setThickness(@Nullable Thickness thickness) {
        this.thickness = thickness;
        if (thickness == null) {
            full.append(Thickness.CANCEL);
        }
        else {
            full.append(thickness.getCode());
        }
    }

    public @Nullable Brink getBrink(boolean inContext) {
        if (!inContext && brink == null && parent != null) {
            return parent.getBrink(false);
        }

        return brink;
    }

    public void setBrink(@Nullable Brink brink) {
        this.brink = brink;
        if (brink == null) {
            full.append(Brink.CANCEL);
        }
        else {
            full.append(brink.getCode());
        }
    }

    public Set<Decoration> getDecorations(boolean inContext) {
        final Set<Decoration> result = EnumSet.noneOf(Decoration.class);

        result.addAll(decorations);

        if (!inContext && parent != null) {
            result.addAll(parent.getDecorations(false));
        }

        return result;
    }

    public boolean getDecoration(Decoration decoration, boolean inContext) {
        return decorations.contains(decoration)
            || (!inContext && parent != null && parent.getDecoration(decoration, false));
    }

    public void setDecoration(Decoration decoration, boolean flag) {
        if (flag) {
            decorations.add(decoration);
            full.append(decoration.getApplierCode());
        }
        else {
            decorations.remove(decoration);
            full.append(decoration.getCancelerCode());
        }
    }

    public void text(String text) {
        full.append(text);
    }

    public void block(Consumer<Colorable> callback) {
        final Colorable colorable = new Colorable(this, full);

        callback.accept(colorable);

        if (foreground != colorable.foreground) {
            setForeground(foreground);
        }

        if (background != colorable.background) {
            setBackground(background);
        }

        if (thickness != colorable.thickness) {
            setThickness(thickness);
        }

        if (brink != colorable.brink) {
            setBrink(brink);
        }

        for (final Decoration decoration : Decoration.values()) {
            if (decorations.contains(decoration) != colorable.decorations.contains(decoration)) {
                setDecoration(decoration, decorations.contains(decoration));
            }
        }
    }

    private String replace(BiFunction<String, String, String> function) {
        final String regex = "(?<prefix>[\\u001B\\u009B])(?<arg>[\\[\\]()#;?]*(?:(?:(?:;[-a-zA-Z\\d/#&.:=?%@~_]+)*|[a-zA-Z\\d]+(?:;[-a-zA-Z\\d/#&.:=?%@~_]*)*)?\\u0007|(?:\\d{1,4}(?:;\\d{0,4})*)?[\\dA-PR-TZcf-ntqry=><~]))";

        return Pattern.compile(regex)
            .matcher(getDecoratedString())
            .replaceAll(result -> {
                final String prefix = result.group("prefix");
                final String arg = result.group("arg");
                return function.apply(prefix, arg);
            });
    }

    public String getRawString() {
        return replace((_, _) -> "");
    }

    public String getDebugString() {
        return replace((prefix, arg) -> switch (prefix) {
            case "\u001b" -> "\\\\u001b";
            case "\u009b" -> "\\\\u009b";
            default -> throw new IllegalStateException("NEVER HAPPENS");
        } + arg);
    }

    public String getDecoratedString() {
        return full + END;
    }

    @Override
    public String toString() {
        return getDecoratedString();
    }

    public static final String END = "\u001b[00m";
}
