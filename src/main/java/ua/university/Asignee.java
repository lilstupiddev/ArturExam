package ua.university;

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
}
