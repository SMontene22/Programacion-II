/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio01;

import java.util.Date;
/**
 *
 * @author Sergio Montenegro
 */
public class Pasaporte {
    private String numero;
    private Date fechaEmision;
    private Foto foto;
    private Titular tiular;
    
    public Pasaporte(String numero, Date fechaEmision, String imagen, String formato) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new Foto(imagen, formato);
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Titular getTiular() {
        return tiular;
    }

    public void setTiular(Titular tiular) {
        this.tiular = tiular;
    }
    
    

}
