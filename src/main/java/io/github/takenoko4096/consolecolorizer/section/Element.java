package io.github.takenoko4096.consolecolorizer.section;

import org.jspecify.annotations.Nullable;

import java.util.Objects;

public abstract class Element<T> {
    protected final T value;

    protected Element(T value) {
        this.value = value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof Element<?> element)) return false;
        if (this.getClass() != obj.getClass()) return false;
        return value == element.value;
    }

    protected abstract String build();
}
