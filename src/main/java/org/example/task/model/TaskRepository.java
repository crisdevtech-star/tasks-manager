package org.example.task.model;

import java.util.List;

public interface TaskRepository {
    public List<Task> getAll();
    public Task findById(String id);
    public void create(Task task);
    public void update(String id, Task task);
    public void remove(String id);
}
