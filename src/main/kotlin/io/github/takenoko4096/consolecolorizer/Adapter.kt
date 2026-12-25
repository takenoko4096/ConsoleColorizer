package io.github.takenoko4096.consolecolorizer

fun colorable(callback: Colorable.() -> Unit) = Colorable.empty().apply(callback)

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

private val NULL = object : IColor {
    override fun getRed(): Int {
        throw UnsupportedOperationException()
    }

    override fun getGreen(): Int {
        throw UnsupportedOperationException()
    }

    override fun getBlue(): Int {
        throw UnsupportedOperationException()
    }

    override fun getForegroundCode(): String {
        throw UnsupportedOperationException()
    }

    override fun getBackgroundCode(): String {
        throw UnsupportedOperationException()
    }
}

fun Colorable.section(
    thickness: Thickness?,
    brink: Brink?,
    foreground: IColor? = NULL,
    background: IColor? = NULL,
    italic: Boolean? = null,
    underlined: Boolean? = null,
    hidden: Boolean? = null,
    inverted: Boolean? = null,
    strikethrough: Boolean? = null,
    callback: Colorable.() -> Unit
) = section {
    if (foreground != NULL) this.foreground = foreground
    if (background != NULL) this.background = background
    this.thickness = thickness
    this.brink = brink
    italic?.let { this.italic = it }
    underlined?.let { this.underlined = it }
    hidden?.let { this.hidden = it }
    strikethrough?.let { this.strikethrough = it }
    callback()
}

fun Colorable.section(
    thickness: Thickness?,
    foreground: IColor? = NULL,
    background: IColor? = NULL,
    italic: Boolean? = null,
    underlined: Boolean? = null,
    hidden: Boolean? = null,
    inverted: Boolean? = null,
    strikethrough: Boolean? = null,
    callback: Colorable.() -> Unit
) = section {
    if (foreground != NULL) this.foreground = foreground
    if (background != NULL) this.background = background
    this.thickness = thickness
    italic?.let { this.italic = it }
    underlined?.let { this.underlined = it }
    hidden?.let { this.hidden = it }
    strikethrough?.let { this.strikethrough = it }
    callback()
}

fun Colorable.section(
    brink: Brink?,
    foreground: IColor? = NULL,
    background: IColor? = NULL,
    italic: Boolean? = null,
    underlined: Boolean? = null,
    hidden: Boolean? = null,
    inverted: Boolean? = null,
    strikethrough: Boolean? = null,
    callback: Colorable.() -> Unit
) = section {
    if (foreground != NULL) this.foreground = foreground
    if (background != NULL) this.background = background
    this.brink = brink
    italic?.let { this.italic = it }
    underlined?.let { this.underlined = it }
    hidden?.let { this.hidden = it }
    strikethrough?.let { this.strikethrough = it }
    callback()
}

fun Colorable.section(
    foreground: IColor? = NULL,
    background: IColor? = NULL,
    italic: Boolean? = null,
    underlined: Boolean? = null,
    hidden: Boolean? = null,
    inverted: Boolean? = null,
    strikethrough: Boolean? = null,
    callback: Colorable.() -> Unit
) = section {
    if (foreground != NULL) this.foreground = foreground
    if (background != NULL) this.background = background
    italic?.let { this.italic = it }
    underlined?.let { this.underlined = it }
    hidden?.let { this.hidden = it }
    strikethrough?.let { this.strikethrough = it }
    callback()
}
