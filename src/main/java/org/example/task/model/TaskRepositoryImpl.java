package org.example.task.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.*;

public class TaskRepositoryImpl implements TaskRepository {

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private Map<String, Task> tasks = new HashMap<>();
    private final String FILE_PATH = "database.json";

    public TaskRepositoryImpl() {
        loadDatabase();
    }

    @Override
    public List<Task> getAll() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public Task findById(String id) {

        Task findTask = tasks.get(id);

        if (findTask == null) {
            throw new NoSuchElementException("Tarea no encontrada"); // Usamos la nativa correcta
        }

        return findTask;
    }

    @Override
    public void create(Task task) {
        tasks.put(task.getId(), task);
        saveDatabase();

    }

    @Override
    public void update(String id, Task task) {
        findById(id);
        tasks.put(id, task);
        saveDatabase();

    }

    @Override
    public void remove(String id) {
        Task removeTask = findById(id);
        tasks.remove(removeTask.getId());
        saveDatabase();
    }

    private void saveDatabase() {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            gson.toJson(tasks, writer);
        } catch (Exception e) {
            System.err.println("Error fatal al guardar en disco: " + e.getMessage());
        }
    }

    private void loadDatabase() {
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return;
        }

        try (FileReader reader = new FileReader(file)) {
            // Magia de Gson: Le explicamos qué tipo exacto de estructura tiene que reconstruir
            Type mapType = new TypeToken<Map<String, Task>>() {
            }.getType();

            tasks = gson.fromJson(reader, mapType);

            // Protección extra: Si el archivo estaba vacío, inicializamos el mapa
            if (tasks == null) {
                tasks = new HashMap<>();
            }
        } catch (Exception e) {
            System.err.println("Error fatal al cargar base de datos: " + e.getMessage());
        }
    }
}
