package logica;

import modelo.ListaEnlazada;
import modelo.Paquete;
import modelo.PaqueteStatus;

public class ZoneList {
    private String nombre;
    private int capacidad;
    private ListaEnlazada<Paquete> paquetes;

    public ZoneList(String nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        paquetes = new ListaEnlazada<>();
    }

    public synchronized void put(Paquete p) throws InterruptedException {
        while (paquetes.size() >= capacidad)
            wait();
        paquetes.agregar(p);
        notifyAll();
    }

    public synchronized Paquete take() throws InterruptedException {
        while (paquetes.isVacia())
            wait();
        int mejor = 0;
        for (int i = 1; i < paquetes.size(); i++) {
            if (paquetes.obtener(i).getPriority().ordinal() < paquetes.obtener(mejor).getPriority().ordinal())
                mejor = i;
        }
        Paquete p = paquetes.eliminar(mejor);
        notifyAll();
        return p;
    }

    public synchronized int size() {
        return paquetes.size();
    }

    public synchronized String listado() {
        String txt  = "";
        for (int i = 0; i < paquetes.size(); i++) {
            Paquete p = paquetes.obtener(i);
            txt+=p + " (" + p.getPriority() + (p.getRuta() > 0 ? ", R" + p.getRuta() : "") + ")\n";
        }
        return txt;
    }

    public synchronized String listadoRuta(int ruta) {
        String txt = "";
        for (int i = 0; i < paquetes.size(); i++) {
            Paquete p = paquetes.obtener(i);
            if (p.getRuta() == ruta)
                txt+=p + " (" + p.getPriority() + ")\n";
        }
        return txt;
    }

    //Getters
    public String getNombre() {
        return nombre;
    }
    public int getCapacidad() {
        return capacidad;
    }
}
