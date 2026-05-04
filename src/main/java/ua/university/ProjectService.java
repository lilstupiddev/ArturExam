package ua.university;
import java.util.List;

public class ProjectService {
    private final List<Project> projects;

    public ProjectService(List<Project> list) {
        this.projects = list;
    }












    public void create(Project p){
        if (p.getStatus() == ProjectStatus.PRJCTcompleted){
            throw new ValidationException("Вже виконано");
        }

        boolean done = projects.stream()
                .anyMatch(x -> x.getTask().equals(p.getTask())
                        && x.getStatus().equals(ProjectStatus.PRJCTcanceled);

        if (done) throw new ValidationException("Завдання відмінено");

        projects.add(p);
    }

    public List<Project> getConfirmedSorted() {
        return projects.stream()
                .filter(p -> p.getStatus() == ProjectStatus.PRJCTconfirmed)
                .sorted((p,b)->p.getStatus().compareTo(b.getStatus()))
                .toList();
    }
}
