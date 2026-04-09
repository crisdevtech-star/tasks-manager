package org.example.task.controller;

import org.example.task.model.Task;
import org.example.task.model.TaskNotFoundException;
import org.example.task.model.TaskRepository;

import java.lang.module.FindException;
import java.util.List;
import java.util.Map;

public class TaskController {

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    public void addTask(Task task) {
        this.repository.create(task);
        System.out.println("La tarea se creo con éxito");
    }

    public void removeTask(String id) {
        try {
            this.repository.remove(id);
            System.out.println("La tarea se elimino con éxito");
        } catch (TaskNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void update(String id, Task updateTask) {
        try {
            this.repository.update(id, updateTask);
            System.out.println("La tarea se actualizo con éxito");
        } catch (TaskNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public Task findById(String id) {
        try {
            Task task = this.repository.findById(id);
            return task;
        } catch (TaskNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public void getAll() {
        List<Task> tasks = this.repository.getAll();
        for (Task task : tasks) {
            System.out.println(task);
        }

    }

}
