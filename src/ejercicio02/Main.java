/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio02;

import java.util.ArrayList;

/**
 *
 * @author Sergio Motenegro
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ArrayList<Figura> figuras = new ArrayList<>();
        
        
        Rectangulo r1 = new Rectangulo(5.0,  4.0, "Rectangulo 1");
        Rectangulo r2 = new Rectangulo(8.0,  6.0, "Rectangulo 2");
        Circulo c1 = new Circulo(15, "Circulo 1");
        Circulo c2 = new Circulo(20, "Circulo 2");
        
        figuras.add(r1);
        figuras.add(r2);
        figuras.add(c1);
        figuras.add(c2);
        
        for(Figura f : figuras){
            f.calcularArea();
        }
        
    }

    
}
