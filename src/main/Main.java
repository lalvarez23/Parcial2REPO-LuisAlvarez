/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import controlador.logincontroler;
import vistaNombre.LoginView;



public class Main {
    public static void main(String[] args) {
        LoginView login = new LoginView();
        logincontroler controler = new logincontroler(login);

        login.setVisible(true);
    }
}
