package io.github.takenoko4096.consolecolorizer;

public class Main {
    public static void main(String[] args) {
        System.out.println(
            Output.text("いい感じの").textColor(Color.Adventure.GREEN)
                .append(
                    Output.text("例").decorate(Decoration.BOLD).textColor(Color.Adventure.DARK_GREEN)
                )
                .append(
                    Output.text("が思いつかないんだよね")
                )
                .build()
        );
    }
}
