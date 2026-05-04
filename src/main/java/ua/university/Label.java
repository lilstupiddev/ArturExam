package ua.university;

import java.util.Objects;

public class Label {
    private final String lbl;

    public Label(String lbl) {
        this.lbl = lbl;
    }

    @Override public int hashCode() {
        return Objects.hash(lbl);
    }

    @Override
    public String toString() {
        return "Label{" +
                "label = " + lbl +
                '}';
    }
}

