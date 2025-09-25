/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio10;
import java.util.Date;
/**
 *
 * @author Sergio Montenegro
 */
public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveDeSeguridad clave;
    private Titular titular;
 
    public CuentaBancaria(String cbu, double saldo, String codigo,
            Date fechaActualizacion ){
        this.cbu = cbu;
        this.saldo = saldo;
        this.clave = new ClaveDeSeguridad(codigo, fechaActualizacion);
    }

    public String getCbu() {return cbu;}

    public double getSaldo() {return saldo;}
    public void setSaldo(double saldo) { this.saldo = saldo; }
    
    public Titular getTitular() { return titular; }
    public void setTitular(Titular titular) {
        this.titular = titular;
        if (titular != null && titular.getCuenta() != this) {
            titular.setCuenta(this); 
        }
    }
    
}
