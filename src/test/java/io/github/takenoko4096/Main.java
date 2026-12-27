package io.github.takenoko4096;

import io.github.takenoko4096.consolecolorizer.Colorable;
import io.github.takenoko4096.consolecolorizer.StandardColor;

public class Main {
    static void main() {
        final Colorable colorable = new Colorable();
        colorable.setForeground(StandardColor.GREEN);
        colorable.text("Hello, World!");
        System.out.println(colorable);
    }
}
