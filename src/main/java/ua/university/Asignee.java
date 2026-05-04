package ua.university;

import java.util.Objects;

public class Asignee {
    private final Long id;
    private final String name;

    public Asignee(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId(){
        return id;
    }

    @Override public boolean equals(Object o){
        return o instanceof Asignee a && Objects.equals(id, a.id);
    }
    @Override public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Asignee{" +
                "id = " + id +
                "name = " + name +
                '}';
    }

}
