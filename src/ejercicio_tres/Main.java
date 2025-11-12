/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_tres;

import java.util.ArrayList;

/**
 *
 * @author Magui
 */
public class Main {
    public static void main(String[] args) {
        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPlanta("Carlos"));
        empleados.add(new EmpleadoPlanta("María"));
        empleados.add(new EmpleadoTemporal("Juan"));
        empleados.add(new EmpleadoTemporal("Sofía"));

        for (Empleado e : empleados) {
            System.out.print(e.nombre + " cobra: $" + e.calcularSueldo());

            if (e instanceof EmpleadoPlanta) {
                System.out.println(" (Empleado de planta)");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println(" (Empleado temporal)");
            }
        }
    }
}
