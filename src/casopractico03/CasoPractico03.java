/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casopractico03;

/**
 *
 * @author smont
 */

import java.util.*;

public class CasoPractico03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Universidad uni = new Universidad("UTN");
        
        // Carga Iniciales para pruebas
        Profesor p1 = new Profesor("P001", "Ana Torres", "Matemática");
        Profesor p2 = new Profesor("P002", "Luis Gómez", "Informática");
        Profesor p3 = new Profesor("P003", "María López", "Física");

       
        Curso c1 = new Curso("C101", "Álgebra");
        Curso c2 = new Curso("C102", "Programación");
        Curso c3 = new Curso("C103", "Física I");
        Curso c4 = new Curso("C104", "Estadística");
        Curso c5 = new Curso("C105", "Bases de Datos");
        
        uni.agregarProfesor(p1);
        uni.agregarProfesor(p2);
        uni.agregarProfesor(p3);

        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

  
        uni.asignarProfesorACurso("C101", "P001");
        uni.asignarProfesorACurso("C104", "P001");
        uni.asignarProfesorACurso("C102", "P002");
        uni.asignarProfesorACurso("C105", "P002");
        uni.asignarProfesorACurso("C103", "P003");

        int opcion;
        do {
            System.out.println("\nMenú de Universidad:");
            System.out.println("1. Crear profesor");
            System.out.println("2. Crear curso");
            System.out.println("3. Asignar profesor a curso");
            System.out.println("4. Listar profesores");                    
            System.out.println("5. Listar cursos");
            System.out.println("6. Reasignar profesor de un curso");
            System.out.println("7. Eliminar curso");
            System.out.println("8. Eliminar profesor");
            System.out.println("9. Reporte de cursos por profesor");
            System.out.println("0. Salir");
            System.out.print("Seleccioná una opción: ");
            String entrada = sc.nextLine();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 : {
                    System.out.print("ID del profesor: ");
                    String id = sc.nextLine();
                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine();
                    System.out.print("Especialidad: ");
                    String especialidad = sc.nextLine();
                    uni.agregarProfesor(new Profesor(id, nombre, especialidad));
                    System.out.println("Profesor creado.");
                    break;
                }
                case 2 : {
                    System.out.print("Código del curso: ");
                    String codigo = sc.nextLine();
                    System.out.print("Nombre del curso: ");
                    String nombre = sc.nextLine();
                    uni.agregarCurso(new Curso(codigo, nombre));
                    System.out.println("Curso creado.");
                    break;
                }
                case 3 : {
                    System.out.print("Código del curso: ");
                    String codigo = sc.nextLine();
                    Curso curso = uni.buscarCursoPorCodigo(codigo);
                    if (curso == null) {
                        System.out.println("Curso no encontrado.");
                        break;
                    }
                    System.out.print("ID del profesor: ");
                    String id = sc.nextLine();
                    Profesor profesor = uni.buscarProfesorPorId(id);
                    if (profesor == null) {
                        System.out.println("Profesor no encontrado.");
                        break;
                    }
                    uni.asignarProfesorACurso(codigo, id);
                    System.out.println("Profesor asignado correctamente al curso.");
                    break;

                }
                case 4 : {
                    System.out.println("Profesores:");
                    uni.listarProfesores();
                    break;
                }
                case 5 : {
                    System.out.println("Cursos:");
                    uni.listarCursos();
                    break;
                }
                case 6 : {
                    System.out.print("Código del curso a reasignar: ");
                    String codigo = sc.nextLine();
                    Curso curso = uni.buscarCursoPorCodigo(codigo);
                    if (curso == null) {
                        System.out.println("Curso no encontrado.");
                        break;
                    }
                    System.out.print("Nuevo ID de profesor: ");
                    String id = sc.nextLine();
                    Profesor nuevoProfesor = uni.buscarProfesorPorId(id);
                    if (nuevoProfesor == null) {
                        System.out.println("Profesor no encontrado.");
                        break;
                    }
                    uni.asignarProfesorACurso(codigo, id);
                    System.out.println("Profesor reasignado correctamente.");
                    break;
                
                }
                case 7 : {
                    System.out.print("Código del curso a eliminar: ");
                    String codigo = sc.nextLine();
                    Curso curso = uni.buscarCursoPorCodigo(codigo);
                    if (curso != null) {
                        uni.eliminarCurso(codigo);
                        System.out.println("Curso eliminado correctamente.");
                    } else {
                        System.out.println("Curso no encontrado. No se realizó la eliminación.");
                    }

                    break;
                }
                case 8 : {
                    System.out.print("ID del profesor a eliminar: ");
                    String id = sc.nextLine();
                    Profesor profesor = uni.buscarProfesorPorId(id);

                    if (profesor != null) {
                        uni.eliminarProfesor(id);
                        System.out.println("Profesor eliminado correctamente.");
                    } else {
                        System.out.println("Profesor no encontrado. No se realizó la eliminación.");
                    }
                    break;

                }
                case 9 : {
                    System.out.println("Reporte de cursos por profesor:");
                    uni.reporteCursosPorProfesor();
                    break;
                }
                case 0 : System.out.println("Saliendo..."); break;
                default : System.out.println("Opción inválida.");
            }

            System.out.println("Presioná ENTER para continuar...");
            sc.nextLine();

        } while (opcion != 0);

        sc.close();
    }
}
