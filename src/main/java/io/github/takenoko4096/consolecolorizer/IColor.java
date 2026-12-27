package io.github.takenoko4096.consolecolorizer;

public sealed interface IColor extends Noneable<IColor> permits Color, StandardColor {
    int getRed();

    int getGreen();

    int getBlue();

    int getRgb();

    String getForegroundCode();

    String getBackgroundCode();
}
