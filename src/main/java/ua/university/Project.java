package ua.university;

import java.util.Objects;

public class Project {
    private final Long id;
    private final Task task;
    private final Asignee asignee;
    private final Label lbl;
    private ProjectStatus status;

    public Project(Long id, Task t, Asignee as, Label l, Task task, Asignee asignee, Label lbl) {
        this.id = id;
        this.task = task;
        this.asignee = asignee;
        this.lbl = lbl;
        this.status = ProjectStatus.PRJCTcreated;
    }


    public void confirm() {
        status = ProjectStatus.PRJCTcreated;
    }

    public void cancel(){
        if (status == ProjectStatus.PRJCTcompleted)
            throw new RuntimeException("(Відмінити неможливо, завдання було виконано)");
        status = ProjectStatus.PRJCTcompleted;
    }

    public void complete() {
        if (status != ProjectStatus.PRJCTconfirmed)
            throw new RuntimeException("Проєкт не підтверджений");
        status = ProjectStatus.PRJCTcompleted;
    }


    public ProjectStatus getStatus() { return status; }
    public Task getTask() { return task; }
    public Label getLabel() {
        return lbl;
    }

    @Override public boolean equals(Object o){
        return o instanceof Project p && Objects.equals(id, p.id);
    }
    @Override public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Project{" +
                "id = " + id +
                ", task = " + task +
                ", asignee = " + asignee +
                ", label for task = " + lbl +
                '}';
    }

}
