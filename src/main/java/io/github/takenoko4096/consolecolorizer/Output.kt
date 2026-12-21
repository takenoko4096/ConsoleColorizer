package io.github.takenoko4096.consolecolorizer

import java.io.FileDescriptor
import java.io.FileOutputStream
import java.io.PrintStream
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets
import java.util.Objects

abstract class AbstractNode<T> protected constructor(protected val value: T) {
    override fun hashCode(): Int {
        return Objects.hash(value)
    }

    override operator fun equals(other: Any?): Boolean {
        if (other == null) return false
        if (other === this) return true
        if (other !is AbstractNode<*>) return false
        if (this::class != other::class) return false
        return value == other.value
    }

    internal abstract fun build(): String
}

class TextNode internal constructor(text: String) : AbstractNode<String>(text) {
    override fun build(): String {
        return value
    }
}

class TextColorNode internal constructor(color: Color) : AbstractNode<Color>(color) {
    override fun build(): String {
        return value.getTextEscapeSequence()
    }
}

class BackgroundColorNode internal constructor(color: Color) : AbstractNode<Color>(color) {
    override fun build(): String {
        return value.getBackgroundEscapeSequence()
    }
}

class DecorationNode internal constructor(decoration: Decoration) : AbstractNode<Decoration>(decoration) {
    override fun build(): String {
        return value.escapeSequence
    }
}

class ResetEscapeSequenceNode internal constructor() : AbstractNode<Unit>(Unit) {
    override fun build(): String {
        return END
    }

    companion object {
        private const val END = "\u001b[00m"

        internal fun buildThenSuffixReset(section: SectionNode): String {
            return section.build() + END
        }
    }
}

open class SectionNode protected constructor(
    modifiers: List<AbstractNode<*>>,
    private var isAdventure: Boolean
) : AbstractNode<Unit>(Unit) {
    private val elements: MutableList<AbstractNode<*>> = mutableListOf()

    init {
        elements.addAll(modifiers)
    }

    private fun modifiers(): List<AbstractNode<*>> {
        val textColors = elements.filterIsInstance<TextColorNode>().distinctBy { it.hashCode() }
        val backgroundColors = elements.filterIsInstance<BackgroundColorNode>().distinctBy { it.hashCode() }
        val decorations = elements.filterIsInstance<DecorationNode>().distinctBy { it.hashCode() }

        val list = mutableListOf<AbstractNode<*>>()
        list.add(ResetEscapeSequenceNode())
        list.addAll(textColors)
        list.addAll(backgroundColors)
        list.addAll(decorations)

        return list
    }

    fun text(string: String) {
        elements.addAll(modifiers())
        elements.add(TextNode(string))
    }

    fun textColor(color: Color) {
        elements.add(TextColorNode(color))
    }

    fun textColor(color: Color.Ansi) {
        elements.add(TextColorNode(color.color))
    }

    fun textColor(color: Color.Adventure) {
        elements.add(TextColorNode(color.color))
    }

    fun backgroundColor(color: Color) {
        elements.add(BackgroundColorNode(color))
    }

    fun backgroundColor(color: Color.Ansi) {
        elements.add(BackgroundColorNode(color.color))
    }

    fun backgroundColor(color: Color.Adventure) {
        elements.add(BackgroundColorNode(color.color))
    }

    fun Color.toTextColor() {
        textColor(this)
    }

    fun Color.toBackgroundColor() {
        backgroundColor(this)
    }

    fun decorate(decoration: Decoration) {
        elements.add(DecorationNode(decoration))
    }

    fun italic() {
        decorate(Decoration.ITALIC)
    }

    fun bold() {
        decorate(Decoration.BOLD)
    }

    fun underlined() {
        decorate(Decoration.UNDERLINED)
    }

    fun brink() {
        decorate(Decoration.BRINK)
    }

    fun fastBrink() {
        decorate(Decoration.FAST_BRINK)
    }

    fun fine() {
        decorate(Decoration.FINE)
    }

    fun hidden() {
        decorate(Decoration.HIDDEN)
    }

    fun section(callback: SectionNode.() -> Unit) {
        val s = SectionNode(modifiers(), isAdventure)
        s.callback()
        elements.add(s)
    }

    override fun build(): String {
        val sb = StringBuilder()

        for (element in elements) {
            sb.append(element.build())
        }

        return sb.toString()
    }

    fun adventure() {
        isAdventure = true
    }

    fun ansi() {
        isAdventure = false
    }

    fun red() = if (isAdventure) Color.Adventure.RED.color else Color.Ansi.RED.color
    fun blue() = if (isAdventure) Color.Adventure.BLUE.color else Color.Ansi.BLUE.color
    fun yellow() = if (isAdventure) Color.Adventure.YELLOW.color else Color.Ansi.YELLOW.color
    fun green() = if (isAdventure) Color.Adventure.GREEN.color else Color.Ansi.GREEN.color
    fun black() = if (isAdventure) Color.Adventure.BLACK.color else Color.Ansi.BLACK.color
    fun white() = if (isAdventure) Color.Adventure.WHITE.color else Color.Ansi.WHITE.color

    fun pink() = if (!isAdventure) Color.Ansi.PINK.color else throw IllegalStateException("please use ansi() beforehand")
    fun purple() = if (!isAdventure) Color.Ansi.PURPLE.color else throw IllegalStateException("please use ansi() beforehand")

    fun lightPurple() = if (isAdventure) Color.Adventure.LIGHT_PURPLE.color else throw IllegalStateException("please use adventure() beforehand")
    fun darkPurple() = if (isAdventure) Color.Adventure.DARK_PURPLE.color else throw IllegalStateException("please use adventure() beforehand")
    fun gold() = if (isAdventure) Color.Adventure.GOLD.color else throw IllegalStateException("please use adventure() beforehand")
    fun aqua() = if (isAdventure) Color.Adventure.AQUA else throw IllegalStateException("please use adventure() beforehand")
    fun darkRed() = if (isAdventure) Color.Adventure.DARK_RED.color else throw IllegalStateException("please use adventure() beforehand")
    fun darkBlue() = if (isAdventure) Color.Adventure.DARK_BLUE.color else throw IllegalStateException("please use adventure() beforehand")
    fun darkGreen() = if (isAdventure) Color.Adventure.DARK_GREEN.color else throw IllegalStateException("please use adventure() beforehand")
    fun gray() = if (isAdventure) Color.Adventure.GRAY.color else throw IllegalStateException("please use adventure() beforehand")
    fun darkGray() = if (isAdventure) Color.Adventure.DARK_GRAY.color else throw IllegalStateException("please use adventure() beforehand")

    fun rgb(r: Int, g: Int, b: Int) = Color.from(r, g, b)
}

class RootSection : SectionNode(listOf(), isAdventure = false)

typealias SectionBasedOutputBuilder = RootSection.() -> Unit

class SectionBasedOutput internal constructor(
    private val callback: SectionBasedOutputBuilder,
    private val printStream: PrintStream
) {
    fun build(): String {
        val section = RootSection()
        section.callback()
        return ResetEscapeSequenceNode.buildThenSuffixReset(section)
    }

    fun println() {
        printStream.println(build())
    }
}

fun fixGarbledStdout() {
    if (System.out.charset() == Charset.forName("windows-31j")) {
        System.setOut(PrintStream(
            FileOutputStream(FileDescriptor.out),
            true,
            StandardCharsets.UTF_8
        ))
    }

    if (System.err.charset() == Charset.forName("windows-31j")) {
        System.setErr(PrintStream(
            FileOutputStream(FileDescriptor.err),
            true,
            StandardCharsets.UTF_8
        ))
    }
}

fun output(printStream: PrintStream = System.out, outputBuilder: SectionBasedOutputBuilder): SectionBasedOutput {
    return SectionBasedOutput(outputBuilder, printStream)
}
