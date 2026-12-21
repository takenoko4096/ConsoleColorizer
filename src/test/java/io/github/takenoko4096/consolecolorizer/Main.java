package io.github.takenoko4096.consolecolorizer;

import io.github.takenoko4096.consolecolorizer.section.SectionElement;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    static void main() {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        System.out.println(
            Colorable.of("いい感じの")
                .append(
                    Colorable.of("例")
                        .decorate(Decoration.BOLD)
                        .textColor(Color.Adventure.DARK_GREEN)
                )
                .append(
                    Colorable.of("が思いつかないんだよね")
                        .textColor(Color.Adventure.AQUA)
                )
                .append(Colorable.of("foo"))
                .build()
        );
    }
}
