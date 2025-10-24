/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio03;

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
        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPlanta("Ana", 120000));
        empleados.add(new EmpleadoTemporal("Luis", 80, 1500));
        empleados.add(new EmpleadoPlanta("Carlos", 135000));
        empleados.add(new EmpleadoTemporal("Marta", 60, 1600));

        for (Empleado e : empleados) {
            System.out.println("Empleado: " + e.nombre);
            System.out.println("Sueldo: $" + e.calcularSueldo());

            if (e instanceof EmpleadoPlanta) {
                System.out.println("Tipo: Planta permanente\n");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println("Tipo: Contrato temporal\n");
            }
        }
    }
}

