package ua.university;

public class Project {
    private final Long id;
    private final Task t;
    private final Asignee as;
    private final Label l;
    private ProjectStatus status;

    public Project(Long id, Task t, Asignee as, Label l) {
        this.id = id;
        this.t = t;
        this.as = as;
        this.l = l;
        this.status = ProjectStatus.PRJCTcreated;
    }


    public void confirm() {
        status = ProjectStatus.PRJCTcreated;
    }

    public void cancel(){
        if (status == ProjectStatus.PRJCTcompleted)
            throw new RuntimeException("Invalid transition (Відмінити неможливо, завдання було виконано)");
        status = ProjectStatus.PRJCTcompleted;
    }

}
