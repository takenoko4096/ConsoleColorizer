package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.NullMarked;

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
    public String getForegroundCode() {
        return TEMPLATE
            .replace("R", String.valueOf(red))
            .replace("G", String.valueOf(green))
            .replace("B", String.valueOf(blue))
            .replace('X', '3');
    }

    @Override
    public String getBackgroundCode() {
        return TEMPLATE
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

    private static final String TEMPLATE = "\u001b[X8;2;R;G;Bm";

    public static final String CANCEL_TEXT_COLOR = "\u001b[39m";

    public static final String CANCEL_BACKGROUND_COLOR = "\u001b[49m";
}
