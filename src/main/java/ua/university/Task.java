package ua.university;

import java.util.Objects;

public class Task {
    private final Long id;
    private final String name;

    public Task(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId(){
        return id;
    }

    @Override public int hashCode() {
        return Objects.hash(id);
    }


    @Override public boolean equals(Object o){
        return o instanceof Task t && Objects.equals(id, t.id);
    }




    @Override
    public String toString() {
        return "Task{" +
                "id = " + id +
                "name = " + name +
                '}';
    }
}
