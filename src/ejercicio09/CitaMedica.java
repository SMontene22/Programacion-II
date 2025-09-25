/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio09;
import java.util.Date;
import java.time.LocalTime;
/**
 *
 * @author Sergio Montenegro
 */
public class CitaMedica {
    private Date fecha;
    private LocalTime hora;
    private Paciente paciente;
    private Profesional profesional;
    
    public CitaMedica(Date fecha, LocalTime hora, 
            Paciente paciente, Profesional profesional) {
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.profesional = profesional;
    }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { 
        this.paciente = paciente; }

    public Profesional getProfesional() { return profesional; }
    public void setProfesional(Profesional profesional) { 
        this.profesional = profesional; }
    
}

