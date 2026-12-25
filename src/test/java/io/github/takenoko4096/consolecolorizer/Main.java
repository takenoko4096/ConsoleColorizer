package io.github.takenoko4096.consolecolorizer;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    static void main() {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        System.out.println(
            Component.of("いい感じの")
                .append(
                    Component.of("例")
                        .decorate(Decoration.ITALIC)
                        .foreground(NamedColor.DARK_GREEN)
                )
                .append(
                    Component.of("が思いつかないんだよね")
                        .foreground(NamedColor.AQUA)
                )
                .append(Component.of("foo"))
                .build()
        );
    }
}
