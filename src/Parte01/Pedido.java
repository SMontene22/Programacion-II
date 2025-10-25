/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parte01;

import java.util.ArrayList;

/**
 *
 * @author Sergio Montenegro
 */
public class Pedido implements Pagable {
    private ArrayList<Producto> productos;
    private Cliente cliente;

    public Pedido(ArrayList<Producto> productos, Cliente cliente) {
        this.productos = productos;
        this.cliente = cliente;
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }

    public void cambiarEstado(String nuevoEstado) {
        // Lógica de cambio de estado...
        cliente.notificar("El estado del pedido cambió a: " + nuevoEstado);
    }
}

