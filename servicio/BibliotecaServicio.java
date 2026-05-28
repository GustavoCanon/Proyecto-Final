/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import model.*;
import estructura.*;
import java.util.*;

public class BibliotecaServicio {
    
    private Map<String, Libro> mapaLibros = new HashMap<>();
    private Map<String, Usuario> mapaUsuarios = new HashMap<>();

    
    private List<Prestamo> listaPrestamos = new LinkedList<>(); 
    private Stack<String> pilaHistorial = new Stack<>();       
    private Map<String, Queue<Usuario>> colasDeEspera = new HashMap<>(); 

    
    private ArbolLibrosBST arbolTitulos = new ArbolLibrosBST();
    private GrafoLibros grafoCategorias = new GrafoLibros();

    private int contadorOperaciones = 1000;

    
    public void registrarLibro(String isbn, String titulo) {
        if (mapaLibros.containsKey(isbn)) {
            System.out.println(" Error: Un libro con ese ISBN ya existe.");
            return;
        }
        Libro nuevoLibro = new Libro(isbn, titulo);
        mapaLibros.put(isbn, nuevoLibro);
        arbolTitulos.insertar(nuevoLibro);
        grafoCategorias.agregarLibro(nuevoLibro);
        colasDeEspera.put(isbn, new LinkedList<>());

        pilaHistorial.push("Registrado nuevo Libro: [" + titulo + "] con ISBN: " + isbn);
        System.out.println("Libro registrado con exito.");
    }

    public void mostrarTodosLosLibros() {
        if (mapaLibros.isEmpty()) {
            System.out.println("La biblioteca no cuenta con libros registrados.");
            return;
        }
        System.out.println("\n Catalogo Alfabetico Ordenado (Arbol BST In-Order)");
        arbolTitulos.mostrarInOrder();
    }

    public void buscarLibroPorIsbn(String isbn) {
        Libro libro = mapaLibros.get(isbn);
        if (libro != null) {
            System.out.println("Encontrado en Base de Datos (Hash): " + libro);
            grafoCategorias.recomendarConectados(isbn);
        } else {
            System.out.println("No se encontro ningun ejemplar con el ISBN proveido.");
        }
    }

    public void buscarLibroPorTitulo(String titulo) {
        Libro libro = arbolTitulos.buscarPorTitulo(titulo);
        if (libro != null) {
            System.out.println("Encontrado en Estructura Jerarquica (BST): " + libro);
            grafoCategorias.recomendarConectados(libro.getIsbn());
        } else {
            System.out.println("No se localizo ningun libro bajo ese titulo exacto.");
        }
    }

    public void asociarLibrosPorCategoria(String isbn1, String isbn2) {
        grafoCategorias.conectarLibros(isbn1, isbn2, mapaLibros);
        pilaHistorial.push("Relacionados tematicamente los libros [" + isbn1 + "] y [" + isbn2 + "]");
        System.out.println("Relacion registrada en el Grafo de conocimiento.");
    }

    // --- MÓDULO GESTIÓN DE USUARIOS ---
    public void registrarUsuario(String id, String nombre) {
        if (mapaUsuarios.containsKey(id)) {
            System.out.println("Error: Ya existe un usuario con este ID.");
            return;
        }
        Usuario usuario = new Usuario(id, nombre);
        mapaUsuarios.put(id, usuario);
        pilaHistorial.push("Registrado nuevo usuario de la UMG: " + nombre);
        System.out.println("Usuario dado de alta.");
    }

    public void mostrarUsuarios() {
        if (mapaUsuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados en el sistema.");
            return;
        }
        System.out.println("\n--- Usuarios Registrados ---");
        for (Usuario u : mapaUsuarios.values()) {
            System.out.println(u);
        }
    }

    
    public void registrarPrestamo(String isbn, String idUsuario) {
        Libro libro = mapaLibros.get(isbn);
        Usuario usuario = mapaUsuarios.get(idUsuario);

        if (libro == null || usuario == null) {
            System.out.println("Error: Verifique que el ISBN del libro y el ID de usuario existan.");
            return;
        }

        if (libro.isDisponible()) {
            libro.setDisponible(false);
            contadorOperaciones++;
            Prestamo prestamo = new Prestamo("OP-" + contadorOperaciones, libro, usuario);
            listaPrestamos.add(prestamo);
            pilaHistorial.push("Prestamo exitoso de [" + libro.getTitulo() + "] a usuario: " + usuario.getNombre());
            System.out.println("Prestamo aprobado. Transaccion generada: OP-" + contadorOperaciones);
        } else {
            System.out.println("El libro no esta disponible. Anadiendo al usuario a la Cola de Espera...");
            colasDeEspera.get(isbn).add(usuario);
            pilaHistorial.push("Usuario " + usuario.getNombre() + " en cola por: " + libro.getTitulo());
            System.out.println("Agregado correctamente a la fila.");
        }
    }

    public void registrarDevolucion(String isbn) {
        Libro libro = mapaLibros.get(isbn);
        if (libro == null) {
            System.out.println("El ISBN especificado no pertenece a ningun libro de esta biblioteca.");
            return;
        }

        
        listaPrestamos.removeIf(p -> p.getLibro().getIsbn().equals(isbn));

        Queue<Usuario> cola = colasDeEspera.get(isbn);
        if (cola != null && !cola.isEmpty()) {
            Usuario siguienteUsuario = cola.poll();
            contadorOperaciones++;
            Prestamo nuevoPrestamo = new Prestamo("OP-" + contadorOperaciones, libro, siguienteUsuario);
            listaPrestamos.add(nuevoPrestamo);
            pilaHistorial.push("Cola atendida automaticamente. Libro asignado a: " + siguienteUsuario.getNombre());
            System.out.println("Libro devuelto. Asignado de forma inmediata al siguiente en cola: " + siguienteUsuario.getNombre());
        } else {
            libro.setDisponible(true);
            pilaHistorial.push("Devolucion procesada. El libro [" + libro.getTitulo() + "] esta nuevamente disponible.");
            System.out.println("El libro ha sido liberado y esta disponible para sala/casa.");
        }
    }

    public void mostrarPrestamosActivos() {
        if (listaPrestamos.isEmpty()) {
            System.out.println("No hay transacciones activas de prestamos.");
            return;
        }
        System.out.println("\n--- Registro Activo de Prestamos (Lista Enlazada) ---");
        for (Prestamo p : listaPrestamos) {
            System.out.println(p);
        }
    }

    public void mostrarHistorialAuditoria() {
        if (pilaHistorial.isEmpty()) {
            System.out.println("No se registran acciones previas.");
            return;
        }
        System.out.println("\n--- Historial Cronologico Inverso de Auditoria (Pila - LIFO) ---");
        
        Stack<String> copia = (Stack<String>) pilaHistorial.clone();
        while (!copia.isEmpty()) {
            System.out.println("[LOG]: " + copia.pop());
        }
    }
}
