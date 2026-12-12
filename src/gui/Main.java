package gui;

import modelo.ListaEnlazada;
import modelo.Paquete;
import modelo.PaqueteStatus;
import modelo.Priority;

public class Main {
    public static void main(String[] args) {
        Paquete p = new Paquete("PKG-001", "Carlos López", "Calle 5", "Gràcia", 4.5, Priority.ALTA);
        System.out.println(p.getInfo());

        System.out.println("\nRECIBIDO -> CLASIFICADO: " + p.setStatus(PaqueteStatus.CLASIFICADO) + " (" + p.getStatus() + ")");
        System.out.println("RECIBIDO -> ALMACENADO: " + p.setStatus(PaqueteStatus.ALMACENADO) + " (" + p.getStatus() + ")");
        System.out.println("ALMACENADO -> ENTREGADO: " + p.setStatus(PaqueteStatus.ENTREGADO) + " (" + p.getStatus() + ")");

        ListaEnlazada<Paquete> lista = new ListaEnlazada<Paquete>();
        lista.agregar(p);
        lista.agregar(new Paquete("PKG-002", "Ana Ruiz", "Av. Diagonal 10", "Eixample", 1.2, Priority.URGENTE));
        System.out.println("\nLista: " + lista.recorrer() + " | Tamaño: " + lista.size());
    }



}
