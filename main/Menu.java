/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;


import servicio.BibliotecaServicio;
import java.util.Scanner;

public class Menu {
    private BibliotecaServicio servicio = new BibliotecaServicio();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        
        servicio.registrarLibro("978-1", "Java Estructuras Basicas");
        servicio.registrarLibro("978-2", "Algoritmos Avanzados");
        servicio.registrarLibro("978-3", "Analisis Numerico");
        servicio.registrarUsuario("UMG-01", "Estudiante Juan Lopez");
        servicio.registrarUsuario("UMG-02", "Catedrática Ana Martinez");
        servicio.asociarLibrosPorCategoria("978-1", "978-2");
        System.out.println(">> Sistema Inicializado con Datos Base de Prueba UMG.\n");

        int opcion = 0;
        do {
            System.out.println("  SISTEMA DE GESTION BIBLIOTECA UNIVERSITARIA");
            System.out.println("1. Registrar un Libro Nuevo");
            System.out.println("2. Ver Catalogo Completo Ordenado (BST)");
            System.out.println("3. Buscar Libro por ISBN (Acceso Hash)");
            System.out.println("4. Buscar Libro por Titulo Fijo (Busqueda BST)");
            System.out.println("5. Conectar Tematicas de Libros (Grafos)");
            System.out.println("6. Registrar un Usuario Nuevo");
            System.out.println("7. Ver Listado de Usuarios");
            System.out.println("8. Solicitar un Prestamo de Libro / Cola Espera");
            System.out.println("9. Devolver un Libro Activo");
            System.out.println("10. Ver Prestamos Vigentes en Circulacion");
            System.out.println("11. Ver Logs de Auditoria (Estructura Pila)");
            System.out.println("12. Salir del Sistema Integrador");
            System.out.print("Seleccione una opcion: ");
            
            try {
                opcion = Integer.parseInt(sc.nextLine());
                procesarOpcion(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un valor numerico valido.");
            }
        } while (opcion != 12);
    }

    private void procesarOpcion(int op) {
        switch (op) {
            case 1:
                System.out.print("Ingrese el ISBN unico del libro: ");
                String isbn = sc.nextLine();
                System.out.print("Ingrese el titulo de la obra: ");
                String titulo = sc.nextLine();
                servicio.registrarLibro(isbn, titulo);
                break;
            case 2:
                servicio.mostrarTodosLosLibros();
                break;
            case 3:
                System.out.print("Ingrese el ISBN a buscar: ");
                servicio.buscarLibroPorIsbn(sc.nextLine());
                break;
            case 4:
                System.out.print("Ingrese el titulo exacto a buscar: ");
                servicio.buscarLibroPorTitulo(sc.nextLine());
                break;
            case 5:
                System.out.print("Ingrese el ISBN del primer libro: ");
                String id1 = sc.nextLine();
                System.out.print("Ingrese el ISBN del segundo libro a conectar: ");
                String id2 = sc.nextLine();
                servicio.asociarLibrosPorCategoria(id1, id2);
                break;
            case 6:
                System.out.print("Asigne el ID unico del usuario: ");
                String uid = sc.nextLine();
                System.out.print("Ingrese el nombre completo del solicitante: ");
                String uname = sc.nextLine();
                servicio.registrarUsuario(uid, uname);
                break;
            case 7:
                servicio.mostrarUsuarios();
                break;
            case 8:
                System.out.print("ISBN del libro solicitado: ");
                String pIsbn = sc.nextLine();
                System.out.print("ID del usuario solicitante: ");
                String pUid = sc.nextLine();
                servicio.registrarPrestamo(pIsbn, pUid);
                break;
            case 9:
                System.out.print("Ingrese el ISBN del libro que retornan: ");
                servicio.registrarDevolucion(sc.nextLine());
                break;
            case 10:
                servicio.mostrarPrestamosActivos();
                break;
            case 11:
                servicio.mostrarHistorialAuditoria();
                break;
            case 12:
                System.out.println("Finalizando sesion del sistema. Exitos en sus parciales.");
                break;
            default:
                System.out.println("Opcion invalida del menu principal.");
        }
    }
}
