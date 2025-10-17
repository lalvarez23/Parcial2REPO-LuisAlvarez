/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vistaNombre;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class vistaLogica extends JFrame {
    private JCheckBox chkVerde, chkAzul, chkRojo;
    private JButton btnAceptar;
    private JTextArea txtResultado;

    public vistaLogica() {

        setTitle("Lógica de colores");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        chkVerde = new JCheckBox("Verde");
        chkAzul = new JCheckBox("Azul");
        chkRojo = new JCheckBox("Rojo");

        btnAceptar = new JButton("Aceptar");
        txtResultado = new JTextArea(6, 20);
        txtResultado.setEditable(false);

        add(chkVerde);
        add(chkAzul);
        add(chkRojo);
        add(btnAceptar);
        add(new JScrollPane(txtResultado));

        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String resultado = "Has seleccionado:\n";

                if (chkVerde.isSelected()) resultado += "- Verde\n";
                if (chkAzul.isSelected()) resultado += "- Azul\n";
                if (chkRojo.isSelected()) resultado += "- Rojo\n";

                if (!chkVerde.isSelected() && !chkAzul.isSelected() && !chkRojo.isSelected()) {
                    resultado = "No seleccionaste ningún color.";
                }

                txtResultado.setText(resultado);
            }
        });
    }

    public static void main(String[] args) {
        // Crear y mostrar la interfaz
        vistaLogica ventana = new vistaLogica();
        ventana.setVisible(true);
    }
}


