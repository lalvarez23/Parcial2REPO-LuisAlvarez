package main;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SALA-4
 */
import logicaNegocioNombre.Persona_Nom_Ced;

public class PersonaMain {
    public static void main(String[] args) {
        // Crear un objeto de tipo Persona_Nom_Ced
        Persona_Nom_Ced persona = new Persona_Nom_Ced(
            "Luis", "Alvarez", 1097783729, 18, "Masculino", "lalvarez23@udi.edu.co"
        );

        // Mostrar la información
        System.out.println(persona.mostrarInformacion());
    }
}
