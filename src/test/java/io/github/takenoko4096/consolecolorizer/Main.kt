package io.github.takenoko4096.consolecolorizer

fun main() {
    fixGarbledStdout()

    output {
        adventure()
        red().toTextColor()
        text("TypeError: 型名 '")
        section {
            gold().toTextColor()
            underlined()
            text("hoge")
        }
        text("' は無効です")
    }.println()
}
