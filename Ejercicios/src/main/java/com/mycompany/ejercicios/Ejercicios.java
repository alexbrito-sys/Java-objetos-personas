package com.mycompany.ejercicios;

public class Ejercicios {

    public static void main(String[] args) {
        System.out.println("Programacion orietado a objetos!");

        Persona persona1 = new Persona("Alex", 25, "Masculino");
        Persona persona2 = new Persona("Isabel", 30, "Femenino");

        persona1.mostrarInformacion();
        persona2.mostrarInformacion();
    }
}
