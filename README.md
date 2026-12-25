# ConsoleColorizer

自分用コンソール出力マークアッパー

## Java

`net.kyori.adventure` に似せた感じ
<br>長いし一応Java用のを用意しただけだからKotlinで書くのが推奨

```java
import com.gmail.takenokoii78.consolecolorizer.Color;
import com.gmail.takenokoii78.consolecolorizer.Decoration;
import com.gmail.takenokoii78.consolecolorizer.Output;

void main() {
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
```
↓
<br>githubって色文字使えないんだ...
<br>出力は ansi エスケープシーケンス
<br>html ではない
```terminaloutput
<span style="color: #55ff55">いい感じの
    <span style="color: #00aa00; font-weight: bold">例</span>
が思いつかないんだよね</span>
```
## Kotlin

DSL記法
`section {}` で装飾環境の切り取りを行う

```kotlin
import com.gmail.takenokoii78.consolecolorizer.component

fun main() {
    component {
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

```
↓
<br>githubって色文字使えないんだ...
<br>出力は ansi エスケープシーケンス
<br>html ではない
```terminaloutput
<span style="color: #ff5555">TypeError: 型名 '
    <span style="color: #ffaa00"><u>hoge</u></span>
' は無効です</span>
```