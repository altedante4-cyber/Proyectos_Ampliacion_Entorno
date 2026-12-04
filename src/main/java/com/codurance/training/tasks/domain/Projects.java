package com.codurance.training.tasks.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public final class Projects implements Iterable<Project> {

    private final List<Project> projects;

    public Projects(List<Project> projects) {
        this.projects = new ArrayList<>(projects);
    }

    public Optional<Project> find(ProjectName name) {
        return projects.stream().filter(project -> project.name().equals(name)).findFirst();
    }

    @Override
    public Iterator<Project> iterator() {
        return Collections.unmodifiableList(projects).iterator();
    }
}
