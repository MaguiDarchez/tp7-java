/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_dos;

import java.util.ArrayList;

/**
 *
 * @author Magui
 */
public class Main {
    public static void main(String[] args) {
        ArrayList<Figura> figuras = new ArrayList<>();

        figuras.add(new Circulo("Círculo 1", 5.0));
        figuras.add(new Rectangulo("Rectángulo 1", 4.0, 6.0));
        figuras.add(new Circulo("Círculo 2", 2.5));
        figuras.add(new Rectangulo("Rectángulo 2", 3.0, 8.0));

        for (Figura f : figuras) {
            System.out.println("El área de " + f.nombre + " es: " + f.calcularArea());
        }
    }
}
