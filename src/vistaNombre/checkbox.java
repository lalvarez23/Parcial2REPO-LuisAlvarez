/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vistaNombre;
  import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;


public class checkbox extends JFrame {
    private JCheckBox chkMostrar;
    private JButton btnMostrar;
    private JTextArea txtSalida;

    public checkbox() {

        setTitle("Mostrar Nombre y Fecha");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        chkMostrar = new JCheckBox("Mostrar información");
        btnMostrar = new JButton("Aceptar");
        txtSalida = new JTextArea(3, 25);
        txtSalida.setEditable(false);

        add(chkMostrar);
        add(btnMostrar);
        add(txtSalida);

        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (chkMostrar.isSelected()) {
                    // Lógica: obtener nombre y fecha actual
                    String nombre = "Luis Alvarez"; // puedes cambiarlo
                    String fecha = LocalDate.now().toString();
                    txtSalida.setText("Nombre: " + nombre + "\nFecha: " + fecha);
                } else {
                    txtSalida.setText("Por favor, selecciona la casilla para mostrar la información.");
                }
            }
        });
    }

    public static void main(String[] args) {
        checkbox ventana = new checkbox();
        ventana.setVisible(true);
    }
}
  

