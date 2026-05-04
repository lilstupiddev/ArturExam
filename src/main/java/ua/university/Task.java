package ua.university;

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
}
