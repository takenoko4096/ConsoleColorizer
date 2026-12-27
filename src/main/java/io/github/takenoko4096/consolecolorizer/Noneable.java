package io.github.takenoko4096.consolecolorizer;

public sealed interface Noneable<T extends Noneable<T>> permits IColor, Thickness, Brink, Noneable.None {
    final class None<T extends Noneable<T>> implements Noneable<T> {
        private None() {}

        static final Noneable<IColor> COLOR = new None<>();
        static final Noneable<Thickness> THICKNESS = new None<>();
        static final Noneable<Brink> BRINK = new None<>();
    }
}
