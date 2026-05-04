package ua.university;

public class Project {
    private final Long id;
    private final Task t;
    private final Asignee as;
    private final Label l;

    public Project(Long id, Task t, Asignee as, Label l) {
        this.id = id;
        this.t = t;
        this.as = as;
        this.l = l;
    }
}
