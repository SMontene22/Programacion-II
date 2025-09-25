/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio07;

/**
 *
 * @author Sergio Montenegro
 */
public class Motor {
    private String tipo;
    private String nroSerie;

    public Motor(String tipo, String nroSerie) {
        this.tipo = tipo;
        this.nroSerie = nroSerie;
    }

    public String getTipo() {return tipo; }
    public void setTipo(String tipo) {this.tipo = tipo;}

    public String getNroSerie() {return nroSerie;}
    public void setNroSerie(String nroSerie) {
        this.nroSerie = nroSerie;}
    
}
