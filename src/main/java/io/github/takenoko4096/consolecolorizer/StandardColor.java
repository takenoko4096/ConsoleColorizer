package io.github.takenoko4096.consolecolorizer;

public enum StandardColor implements IColor {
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

    StandardColor(int rgb) {
        this.color = Color.from(rgb);
    }

    @Override
    public int getRed() {
        return color.getRed();
    }

    @Override
    public int getGreen() {
        return color.getGreen();
    }

    @Override
    public int getBlue() {
        return color.getBlue();
    }

    @Override
    public int getRgb() {
        return color.getRgb();
    }

    @Override
    public String getForegroundCode() {
        return color.getForegroundCode();
    }

    @Override
    public String getBackgroundCode() {
        return color.getBackgroundCode();
    }
}
