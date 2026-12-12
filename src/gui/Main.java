package gui;

import modelo.ListaEnlazada;

public class Main {
    public static void main(String[] args) {
        ListaEnlazada<String> lista = new ListaEnlazada<String>();
        System.out.println("Vacía: " + lista.isVacia());
        lista.agregar("PKG-001");
        lista.agregar("PKG-002");
        lista.agregar("PKG-003");
        System.out.println("Lista: " + lista.recorrer() + " | Tamaño: " + lista.size());

    }



}
