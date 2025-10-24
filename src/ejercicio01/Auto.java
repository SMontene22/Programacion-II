/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio01;

/**
 *
 * @author Sergio Montenegro
 */
public class Auto extends Vehiculo { 
    private int cantidadDePuertas;
    
    public Auto(int cantidadDePuertas, String marca, String modelo) {
        super(marca, modelo);
        this.cantidadDePuertas = cantidadDePuertas;
    }


    @Override
    public void mostrarInfo(){
        System.out.println("Modelo: " + this.modelo + " - Marca: " + this.marca + " - Cantidad de puertas: " + cantidadDePuertas);
    }
    
}
