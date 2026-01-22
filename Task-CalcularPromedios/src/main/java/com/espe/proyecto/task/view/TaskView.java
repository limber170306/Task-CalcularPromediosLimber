package com.espe.proyecto.task.view;

import javax.swing.*;
import java.awt.event.ActionListener;

public class TaskView extends JFrame {

    private JPanel mainPanel;
    private JTextField txtName;
    private JTextField txtGrade1;
    private JTextField txtGrade2;
    private JTextField txtGrade3;
    private JButton btnCalculate;
    private JButton btnClear;
    private JLabel lblResult;

    public TaskView() {
        setContentPane(mainPanel);

        setTitle("Sistema de Calificaciones - ESPE");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        pack();
        setLocationRelativeTo(null);

    }

    public String getNameInput() { return txtName.getText().trim(); }
    public String getG1() { return txtGrade1.getText().trim(); }
    public String getG2() { return txtGrade2.getText().trim(); }
    public String getG3() { return txtGrade3.getText().trim(); }


    public void setResultado(String texto) {
        lblResult.setText(texto);
    }


    public void limpiar() {
        txtName.setText("");
        txtGrade1.setText("");
        txtGrade2.setText("");
        txtGrade3.setText("");
        lblResult.setText("Resultado: ");
    }

    public void conectarBoton(ActionListener listener) {
        btnCalculate.addActionListener(listener);
    }

    public void conectarLimpiar(ActionListener listener) {
        btnClear.addActionListener(listener);
    }
}