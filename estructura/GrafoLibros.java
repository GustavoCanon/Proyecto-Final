/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructura;
import model.Libro;
import java.util.*;

public class GrafoLibros {
    private Map<String, List<Libro>> listaAdyacencia;

    public GrafoLibros() {
        this.listaAdyacencia = new HashMap<>();
    }

    public void agregarLibro(Libro libro) {
        listaAdyacencia.putIfAbsent(libro.getIsbn(), new ArrayList<>());
    }

    public void conectarLibros(String isbn1, String isbn2, Map<String, Libro> mapaLibros) {
        Libro l1 = mapaLibros.get(isbn1);
        Libro l2 = mapaLibros.get(isbn2);

        if (l1 != null && l2 != null) {
            if (!listaAdyacencia.get(isbn1).contains(l2)) listaAdyacencia.get(isbn1).add(l2);
            if (!listaAdyacencia.get(isbn2).contains(l1)) listaAdyacencia.get(isbn2).add(l1);
        }
    }

    public void recomendarConectados(String isbn) {
        List<Libro> conectados = listaAdyacencia.get(isbn);
        if (conectados == null || conectados.isEmpty()) {
            System.out.println("No hay recomendaciones o libros relacionados registrados para este ejemplar.");
        } else {
            System.out.println("--- Libros Recomendados / Relacionados Tematicamente ---");
            for (Libro l : conectados) {
                System.out.println(" -> " + l.getTitulo() + " (" + l.getIsbn() + ")");
            }
        }
    }
}