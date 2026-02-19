package io.github.takenoko4096.consolecolorizer;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class Color {
    private final String escapeSequence;

    private Color(String escapeSequence) {
        this.escapeSequence = escapeSequence;
    }

    protected String textEscapeSequence() {
        return escapeSequence.replace('X', '3');
    }

    protected String backgroundEscapeSequence() {
        return escapeSequence.replace('X', '4');
    }

    public static Color from(int color) {
        final String INT = "\u001b[X8;5;Nm";
        return new Color(INT.replace("N", String.valueOf(color)));
    }

    public static Color from(int red, int green, int blue) {
        final String RGB = "\u001b[X8;2;R;G;Bm";
        return new Color(RGB
            .replace("R", String.valueOf(red))
            .replace("G", String.valueOf(green))
            .replace("B", String.valueOf(blue))
        );
    }

    public enum Ansi {
        BLACK(0),
        RED(1),
        GREEN(2),
        YELLOW(3),
        PURPLE(4),
        PINK(5),
        BLUE(6),
        WHITE(7);

        private final Color color;

        Ansi(int i) {
            this.color = new Color(TEMPLATE.replace("N", String.valueOf(i)));
        }

        Color getColor() {
            return color;
        }

        private static final String TEMPLATE = "\u001b[00;XNm";
    }

    public enum Adventure {
        BLACK(0x000000),
        DARK_BLUE(0x0000aa),
        DARK_GREEN(0x00aa00),
        DARK_AQUA(0x00aaaa),
        DARK_RED(0xaa0000),
        DARK_PURPLE(0xaa00aa),
        GOLD(0xffaa00),
        GRAY(0xaaaaaa),
        DARK_GRAY(0x555555),
        BLUE(0x5555ff),
        GREEN(0x55ff55),
        AQUA(0x55ffff),
        RED(0xff5555),
        LIGHT_PURPLE(0xff55ff),
        YELLOW(0xffff55),
        WHITE(0xffffff);

        private final Color color;

        Adventure(int color) {
            this.color = Color.from(
                (color >> 16) & 0xff,
                (color >> 8) & 0xff,
                color & 0xff
            );
        }

        public Color getColor() {
            return color;
        }
    }
}
