/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casopractico01;

import java.util.Scanner;

/**
 *
 * @author Sergio Montenegro
 */
public class CasoPractico01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        Scanner sc = new Scanner(System.in);

        // Cargar productos iniciales
        inventario.agregarProducto(new Producto("A001", "Arroz", 850, 50, CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("E002", "Notebook", 2500, 10, CategoriaProducto.ELECTRONICA));
        inventario.agregarProducto(new Producto("R003", "Campera", 1800, 20, CategoriaProducto.ROPA));
        inventario.agregarProducto(new Producto("H004", "Silla", 1200, 15, CategoriaProducto.HOGAR));
        inventario.agregarProducto(new Producto("E005", "Auriculares", 950, 30, CategoriaProducto.ELECTRONICA));

        int opcion;
        do {
            System.out.println("\n Menú de Inventario:");
            System.out.println("1. Buscar producto por ID");
            System.out.println("2. Eliminar producto por ID");
            System.out.println("3. Actualizar stock");
            System.out.println("4. Agregar nuevo producto");
            System.out.println("5. Listar productos");
            System.out.println("0. Salir");
            System.out.print("Seleccioná una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1: {
                    System.out.print("Ingresá el ID del producto: ");
                    String id = sc.nextLine();
                    Producto p = inventario.buscarProductoPorId(id);
                    if (p != null) p.mostrarInfo();
                    else System.out.println("Producto no encontrado.");
                    break;

                }
                case 2: {
                    System.out.print("Ingresá el ID del producto a eliminar: ");
                    String id = sc.nextLine();
                    Producto p = inventario.buscarProductoPorId(id);
                    if (p != null) {
                        inventario.eliminarProducto(id);
                        System.out.println("Producto eliminado.");
                    } else {
                        System.out.println("Producto no encontrado. No se realizó la eliminación.");
                    }
                    break;

                }
                case 3: {
                    System.out.print("Ingresá el ID del producto: ");
                    String id = sc.nextLine();
                    Producto p = inventario.buscarProductoPorId(id);

                    if (p != null) {
                        System.out.print("Nueva cantidad: ");
                        int nuevaCantidad = sc.nextInt();
                        sc.nextLine(); // limpiar buffer
                        if (nuevaCantidad >= 0) {
                            inventario.actualizarStock(id, nuevaCantidad);
                            System.out.println("Stock actualizado correctamente.");
                        } else {
                            System.out.println("La cantidad debe ser un número positivo.");
                        }
                    } else {
                        System.out.println("Producto no encontrado. No se actualizó el stock.");
                    }
                    break;

                }
                case 4: {
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Categoría (ALIMENTOS, ELECTRONICA, ROPA, HOGAR): ");
                    String catStr = sc.nextLine().toUpperCase();
                    CategoriaProducto categoria = CategoriaProducto.valueOf(catStr);

                    Producto nuevo = new Producto(id, nombre, precio, cantidad, categoria);
                    inventario.agregarProducto(nuevo);
                    System.out.println("Producto agregado.");
                    break;

                }
                case 5: {
                    System.out.println("Listado de productos:");
                    inventario.listarProductos();
                    break;

                }
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }
            
            System.out.println("Presioná ENTER para continuar...");
            sc.nextLine();

        } while (opcion != 0);

    }
}
