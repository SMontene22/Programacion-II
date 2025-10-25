/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parte01;

/**
 *
 * @author Sergio Montenegro
 */
public class PayPal implements PagoConDescuento {
    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.95; // 5% de descuento
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pagando con PayPal: $" + monto);
    }
}

