/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Prestamo {
    private String idOperacion;
    private Libro libro;
    private Usuario usuario;

    public Prestamo(String idOperacion, Libro libro, Usuario usuario) {
        this.idOperacion = idOperacion;
        this.libro = libro;
        this.usuario = usuario;
    }

    public String getIdOperacion() { return idOperacion; }
    public Libro getLibro() { return libro; }
    public Usuario getUsuario() { return usuario; }

    @Override
    public String toString() {
        return "Transaccion [" + idOperacion + "] -> " + usuario.getNombre() + " tiene: \"" + libro.getTitulo() + "\"";
    }
}