/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casopractico03;

/**
 *
 * @author Sergio Montenegro
 */
public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesor = null;
    }

    public void setProfesor(Profesor nuevo) {
        if (this.profesor != null) {
            this.profesor.eliminarCurso(this);
        }
        this.profesor = nuevo;
        if (nuevo != null && !nuevo.getCursos().contains(this)) {
            nuevo.agregarCurso(this);
        }
    }

    public void mostrarInfo() {
        System.out.println("Curso: " + nombre + " | Código: " + codigo +
                           " | Profesor: " + (profesor != null ? profesor.getNombre() : "Sin asignar"));
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Profesor getProfesor() { return profesor; }
}