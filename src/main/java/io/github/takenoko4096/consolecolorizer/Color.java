package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

@NullMarked
public final class Color implements IColor {
    private final int red;

    private final int green;

    private final int blue;

    private Color(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    @Override
    public int hashCode() {
        return Objects.hash(red, green, blue);
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof IColor color)) {
            return false;
        }

        return red == color.getRed() && green == color.getGreen() && blue == color.getBlue();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + String.format("(%d, %d, %d)", red, green, blue);
    }

    @Override
    public int getRed() {
        return red;
    }

    @Override
    public int getGreen() {
        return green;
    }

    @Override
    public int getBlue() {
        return blue;
    }

    @Override
    public int getRgb() {
        return red << 16 | green << 8 | blue;
    }

    @Override
    public String getForegroundCode() {
        return TEMPLATE_RGB
            .replace("R", String.valueOf(red))
            .replace("G", String.valueOf(green))
            .replace("B", String.valueOf(blue))
            .replace('X', '3');
    }

    @Override
    public String getBackgroundCode() {
        return TEMPLATE_RGB
            .replace("R", String.valueOf(red))
            .replace("G", String.valueOf(green))
            .replace("B", String.valueOf(blue))
            .replace('X', '4');
    }

    public static Color from(int rgb) {
        return new Color((rgb >> 16) & 0xff, (rgb >> 8) & 0xff, rgb & 0xff);
    }

    public static Color from(int red, int green, int blue) {
        return new Color(red, green, blue);
    }

    public static final String TEMPLATE_RGB = "\u001b[X8;2;R;G;Bm";

    public static final String CANCEL_FOREGROUND = "\u001b[39m";

    public static final String CANCEL_BACKGROUND = "\u001b[49m";
}
