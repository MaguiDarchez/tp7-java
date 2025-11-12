/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_cinco;

import java.util.ArrayList;

/**
 *
 * @author Magui
 */
public class Main {
    public static void main(String[] args) {
        ArrayList<Pagable> mediosPago = new ArrayList<>();

        mediosPago.add(new Efectivo());
        mediosPago.add(new TarjetaCredito());
        mediosPago.add(new Transferencia());

        for (Pagable p : mediosPago) {
            procesarPago(p);
        }
    }

    public static void procesarPago(Pagable medio) {
        medio.pagar();
    }
}
