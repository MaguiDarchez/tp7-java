/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_cinco;

/**
 *
 * @author Magui
 */
public class TarjetaCredito implements Pagable {
    @Override
    public void pagar() {
        System.out.println("Pago realizado con tarjeta de crédito.");
    }
}
