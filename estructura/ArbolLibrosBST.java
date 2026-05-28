/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructura;

import model.Libro;

public class ArbolLibrosBST {
    private NodoArbol raiz;

    public void insertar(Libro libro) {
        raiz = insertarRec(raiz, libro);
    }

    private NodoArbol insertarRec(NodoArbol raiz, Libro libro) {
        if (raiz == null) {
            return new NodoArbol(libro);
        }
        if (libro.getTitulo().compareToIgnoreCase(raiz.libro.getTitulo()) < 0) {
            raiz.izquierdo = insertarRec(raiz.izquierdo, libro);
        } else {
            raiz.derecho = insertarRec(raiz.derecho, libro);
        }
        return raiz;
    }

    public Libro buscarPorTitulo(String titulo) {
        return buscarRec(raiz, titulo);
    }

    private Libro buscarRec(NodoArbol raiz, String titulo) {
        if (raiz == null) return null;
        if (raiz.libro.getTitulo().equalsIgnoreCase(titulo)) return raiz.libro;

        if (titulo.compareToIgnoreCase(raiz.libro.getTitulo()) < 0) {
            return buscarRec(raiz.izquierdo, titulo);
        }
        return buscarRec(raiz.derecho, titulo);
    }

    public void mostrarInOrder() {
        inOrderRec(raiz);
    }

    private void inOrderRec(NodoArbol raiz) {
        if (raiz != null) {
            inOrderRec(raiz.izquierdo);
            System.out.println(raiz.libro);
            inOrderRec(raiz.derecho);
        }
    }
}