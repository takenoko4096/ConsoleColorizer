package io.github.takenoko4096.consolecolorizer;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    static void main() {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        System.out.println("Hello World!");
    }
}
