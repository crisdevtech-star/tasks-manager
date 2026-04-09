package org.example.task.view;

import org.example.task.controller.TaskController;
import org.example.task.model.Task;
import org.example.task.model.TaskNotFoundException;

import java.lang.module.FindException;
import java.util.Map;
import java.util.Scanner;

public class TaskView {

    private TaskController controller;
    private Scanner scanner;

    public TaskView(TaskController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }


    public void showMenu() {
        final int REGISTER = 1; // Registrar Tarea
        final int REMOVE = 2; // ELiminar Tarea
        final int VIEW = 3; // Ver Todos las tareas
        final int EDIT = 4; // Editar una tarea;
        final int SIGN_OUT = 5; // Salir cerrar programa

        int option;
        do {

            IO.println("Opcion 1: Registrar");
            IO.println("Opcion 2: Eliminar");
            IO.println("Opcion 3: Ver las tareas");
            IO.println("Opcion 4: Editar");
            IO.println("Opcion 5: Salir");

            option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case REGISTER -> {
                    try {
                        IO.println("Iniciando Registro");

                        String title;
                        String description;
                        String isComplete;
                        for (int i = 1; i <= 3; i++) {
                            IO.println("Cargando... paso " + i + " de 3");
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                IO.println("Error en el servidor");
                            }
                        }

                        System.out.println("Ingrese un titulo");

                        title = scanner.nextLine();

                        System.out.println("Ingrese una descripción");

                        description = scanner.nextLine();

                        System.out.println("Ingrese el estado (true|false)");

                        isComplete = scanner.nextLine();

                        Task newTask = new Task(title, description, Boolean.parseBoolean(isComplete));
                        this.controller.addTask(newTask);
                        for (int i = 1; i <= 3; i++) {
                            IO.println("Cargando... paso " + i + " de 3");
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                IO.println("Error en el servidor");
                            }
                        }

                        IO.println("¡Tarea agrega correctamente!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error de validación: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Error en desconocido");
                    }
                }
                case REMOVE -> {
                    try {
                        IO.println("Ingrese el id de la tarea a eliminar");

                        String id = scanner.nextLine();
                        this.controller.removeTask(id);
                    } catch (TaskNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Error desconocido");
                    }
                }
                case EDIT -> {
                    try {
                        IO.println("Ingrese el ID de la tarea a editar:");
                        String id = scanner.nextLine();

                        Task currentTask = this.controller.findById(id);

                        System.out.println("Título actual: " + currentTask.getTitle());
                        System.out.println("Nuevo título (presione Enter para mantener el actual):");
                        String newTitle = scanner.nextLine();
                        if (!newTitle.trim().isEmpty()) {
                            currentTask.setTitle(newTitle);
                        }

                        System.out.println("Descripción actual: " + currentTask.getDescription());
                        System.out.println("Nueva descripción (presione Enter para mantener la actual):");
                        String newDescription = scanner.nextLine();
                        if (!newDescription.trim().isEmpty()) {
                            currentTask.setDescription(newDescription);
                        }

                        System.out.println("¿Está completada? (" + currentTask.getComplete() + ") - Ingrese true/false o presione Enter para mantener:");
                        String newStatus = scanner.nextLine();
                        if (!newStatus.trim().isEmpty()) {
                            currentTask.setComplete(Boolean.parseBoolean(newStatus));
                        }

                        this.controller.update(id, currentTask);
                        System.out.println("¡Tarea actualizada con éxito!");

                    } catch (TaskNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Error desconocido al editar.");
                    }
                }
                case VIEW -> {
                    IO.println("Estos son todos las tareas");
                    this.controller.getAll();
                }
                case SIGN_OUT -> {
                    IO.println("Salida Exitosa");
                    scanner.close();
                }
                default -> {
                    IO.println("Opción no valida");
                }
            }
            ;

        } while (option != SIGN_OUT);
    }

}
