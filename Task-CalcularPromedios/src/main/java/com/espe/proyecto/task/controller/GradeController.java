package com.espe.proyecto.task.controller;

import com.espe.proyecto.task.view.TaskView;
import com.espe.proyecto.task.model.GradeManager;
import com.espe.proyecto.task.excepciones.TaskValidationException;
import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class GradeController {
    private TaskView vista;
    private GradeManager modelo;

    public GradeController(TaskView vista, GradeManager modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.vista.conectarBoton(e -> calcular());
        this.vista.conectarLimpiar(e -> this.vista.limpiar());
    }

    private void calcular() {
        try {
            String nombre = vista.getNameInput();

            // Validar nombre
            if (nombre.isEmpty() || !nombre.matches("^[a-zA-Z\\s]+$")) {
                throw new TaskValidationException("Nombre inválido: Use solo letras.");
            }

            // Validar notas
            double n1 = validarNota(vista.getG1());
            double n2 = validarNota(vista.getG2());
            double n3 = validarNota(vista.getG3());

            // Cálculo y salida
            double promedio = modelo.calculateAverage(n1, n2, n3);
            DecimalFormat df = new DecimalFormat("#.##");
            vista.setResultado("Estudiante: " + nombre + " | Promedio: " + df.format(promedio));

        } catch (TaskValidationException ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Las notas deben ser números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private double validarNota(String notaStr) throws TaskValidationException {
        double nota = Double.parseDouble(notaStr);
        if (nota < 0 || nota > 10) {
            throw new TaskValidationException("Las notas deben estar entre 0 y 10.");
        }
        return nota;
    }
}