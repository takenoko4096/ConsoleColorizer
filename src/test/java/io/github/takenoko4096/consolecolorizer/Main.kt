package io.github.takenoko4096.consolecolorizer

fun main() {
    val c = colorable {
        foreground = NamedColor.BLUE
        text("foo")
        section(inverted = true) {
            foreground = NamedColor.RED
            strikethrough = true
            thickness = Thickness.BOLD
            italic = true
            text("bar")
        }
        text("baz")
    }

    println(c.rawString)
    println(c)
}
