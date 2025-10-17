/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import javax.swing.*;
import vistaNombre.LoginView;


public class logincontroler {
    
    private LoginView loginView;


    public logincontroler(LoginView loginView) {
        this.loginView = loginView;


        this.loginView.addLoginListener(e -> validarAcceso());
    }

    private void validarAcceso() {
        String usuario = loginView.getUsuario();
        String pass = loginView.getPassword();

        if (usuario.equals("luis") && pass.equals("123")) {
            JOptionPane.showMessageDialog(null, "Acceso correcto");
            loginView.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
        }
    }
    
    
}



