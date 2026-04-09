package org.example;

import com.google.gson.Gson;
import org.example.task.controller.TaskController;
import org.example.task.model.TaskRepositoryImpl;
import org.example.task.view.TaskView;

public class Main {
    static void main() {

        TaskRepositoryImpl repository = new TaskRepositoryImpl();
        TaskController controller = new TaskController(repository);
        TaskView view = new TaskView(controller);
        view.showMenu();


    }
}
