package io.github.takenoko4096.consolecolorizer

fun colorable(callback: Colorable.() -> Unit) = Colorable().apply(callback)

fun Colorable.section(callback: Colorable.() -> Unit) = block(callback)

var Colorable.foreground: IColor?
    get() = getForeground(false)
    set(foreground) = setForeground(foreground)

var Colorable.background: IColor?
    get() = getBackground(false)
    set(background) = setBackground(background)

var Colorable.thickness: Thickness?
    get() = getThickness(false)
    set(thickness) = setThickness(thickness)

var Colorable.brink: Brink?
    get() = getBrink(false)
    set(brink) = setBrink(brink)

var Colorable.italic: Boolean
    get() = getDecoration(Decoration.ITALIC, false)
    set(italic) = setDecoration(Decoration.ITALIC, italic)

var Colorable.underlined: Boolean
    get() = getDecoration(Decoration.UNDERLINED, false)
    set(underlined) = setDecoration(Decoration.UNDERLINED, underlined)

var Colorable.hidden: Boolean
    get() = getDecoration(Decoration.HIDDEN, false)
    set(hidden) = setDecoration(Decoration.HIDDEN, hidden)

var Colorable.inverted: Boolean
    get() = getDecoration(Decoration.INVERTED, false)
    set(inverted) = setDecoration(Decoration.INVERTED, inverted)

var Colorable.strikethrough: Boolean
    get() = getDecoration(Decoration.STRIKETHROUGH, false)
    set(strikethrough) = setDecoration(Decoration.STRIKETHROUGH, strikethrough)

val Colorable.decorations: Set<Decoration>
    get() = getDecorations(false)

fun Colorable.section(
    foreground: Noneable<IColor>? = Noneable.None.COLOR,
    background: Noneable<IColor>? = Noneable.None.COLOR,
    thickness: Noneable<Thickness>? = Noneable.None.THICKNESS,
    brink: Noneable<Brink>? = Noneable.None.BRINK,
    italic: Boolean? = null,
    underlined: Boolean? = null,
    hidden: Boolean? = null,
    inverted: Boolean? = null,
    strikethrough: Boolean? = null,
    callback: Colorable.() -> Unit
) = section {
    if (foreground is IColor?) this.foreground = foreground
    if (background is IColor?) this.background = background
    if (thickness is Thickness?) this.thickness = thickness
    if (brink is Brink?) this.brink = brink

    italic?.let { this.italic = it }
    underlined?.let { this.underlined = it }
    hidden?.let { this.hidden = it }
    inverted?.let { this.inverted = it }
    strikethrough?.let { this.strikethrough = it }

    callback()
}

fun Colorable.text(
    text: String,
    foreground: Noneable<IColor>? = Noneable.None.COLOR,
    background: Noneable<IColor>? = Noneable.None.COLOR,
    thickness: Noneable<Thickness>? = Noneable.None.THICKNESS,
    brink: Noneable<Brink>? = Noneable.None.BRINK,
    italic: Boolean? = null,
    underlined: Boolean? = null,
    hidden: Boolean? = null,
    inverted: Boolean? = null,
    strikethrough: Boolean? = null
) = section(foreground, background, thickness, brink, italic, underlined, hidden, inverted, strikethrough) { text(text) }
