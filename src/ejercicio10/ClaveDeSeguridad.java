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
public class ClaveDeSeguridad {
    private String codigo;
    private Date ultimaActualizacion;

    public ClaveDeSeguridad(String codigo, Date ultimaActualizacion) {
        this.codigo = codigo;
        this.ultimaActualizacion = ultimaActualizacion;
    }
    
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public Date getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion (Date ultimaActualizacion) { 
        this.ultimaActualizacion = ultimaActualizacion; }

}
