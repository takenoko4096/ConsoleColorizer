package io.github.takenoko4096.consolecolorizer.section;

import io.github.takenoko4096.consolecolorizer.Color;
import io.github.takenoko4096.consolecolorizer.Decoration;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

public final class SectionElement extends Element<List<Element<?>>> {
    private SectionElement(Collection<Element<?>> elements) {
        final List<Element<?>> list = new ArrayList<>(elements);
        super(list);
    }

    public SectionElement() {
        this(List.of());
    }

    private List<Element<?>> getModifier() {
        final List<Element<?>> modifier = new ArrayList<>(List.of(EndElement.END));

        modifier.addAll(
            value.stream()
                .filter(x -> x instanceof TextColorElement)
                .distinct()
                .toList()
        );

        modifier.addAll(
            value.stream()
                .filter(x -> x instanceof BackgroundColorElement)
                .distinct()
                .toList()
        );

        modifier.addAll(
            value.stream()
                .filter(x -> x instanceof DecorationElement)
                .distinct()
                .toList()
        );

        return modifier;
    }

    public void text(String text) {
        value.addAll(getModifier());
        value.add(new TextElement(text));
    }

    public void textColor(Color color) {
        value.add(new TextColorElement(color));
    }

    public void backgroundColor(Color color) {
        value.add(new BackgroundColorElement(color));
    }

    public void decorate(Decoration decoration) {
        value.add(new DecorationElement(decoration));
    }

    public void section(Consumer<SectionElement> callback) {
        final SectionElement section = new SectionElement(getModifier());
        callback.accept(section);
        value.add(section);
    }

    @Override
    protected String build() {
        final StringBuilder sb = new StringBuilder();

        for (final Element<?> element : value) {
            sb.append(element.build());
        }

        return sb.toString();
    }
}
