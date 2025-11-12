/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_tres;

/**
 *
 * @author Magui
 */
public class EmpleadoPlanta extends Empleado {
    public EmpleadoPlanta(String nombre) {
        super(nombre);
    }

    @Override
    public double calcularSueldo() {
        return 900000.0;
    }
}