package ua.university;

import java.util.List;

public class ProjectScheduleService {
    public long countAppointments(List<Project> list) {
        return list.stream().count();
    }
}