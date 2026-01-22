package com.espe.proyecto.task;

import com.espe.proyecto.task.controller.GradeController;
import com.espe.proyecto.task.model.GradeManager;
import com.espe.proyecto.task.view.TaskView;

import javax.swing.SwingUtilities;

public class Main {
    static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            TaskView vista = new TaskView();

            GradeManager modelo = new GradeManager();

            new GradeController(vista, modelo);

            vista.setVisible(true);
        });
    }
}