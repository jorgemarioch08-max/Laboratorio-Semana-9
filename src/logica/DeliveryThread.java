package logica;

import modelo.RepartidorStatus;
import modelo.ListaEnlazada;
import modelo.Paquete;
import modelo.PaqueteStatus;

import java.util.Random;

public class DeliveryThread extends Thread {
    public static final int maxAttempts=3;

    private int id;
    private String nombre;
    private int capacidad;
    private int ruta;
    private volatile RepartidorStatus status;
    private volatile int entregados;
    private volatile int carga;
    private LogisticaManager manager;
    private Random rd;

    public DeliveryThread(int id, int capacidad, int ruta, LogisticaManager manager) {
        this.id = id;
        this.capacidad = capacidad;
        this.ruta = ruta;
        this.manager = manager;
        nombre = "Repartidor-" + id;
        status = RepartidorStatus.DISPONIBLE;
        entregados = 0;
        carga = 0;
        rd = new Random();
    }
    @Override
    public void run() {
        while (manager.isRunning()) {
            try {
                ListaEnlazada<Paquete> paquetes = new ListaEnlazada<>();
                status = RepartidorStatus.DISPONIBLE;
                Paquete p = manager.getDispatchList().takeRuta(ruta, 0);
                manager.getControl().checkPausa();
                status = RepartidorStatus.CARGANDO;
                cargar(paquetes, p);
                while (paquetes.size() < capacidad) {
                    Paquete siguiente = manager.getDispatchList().takeRuta(ruta, 5000);
                    if (siguiente == null)
                        break;
                    cargar(paquetes, siguiente);
                }
                manager.getControl().checkPausa();

                status = RepartidorStatus.EN_RUTA;
                manager.log(nombre + " sale a Ruta " + ruta + " con " + carga + "/" + capacidad + " paquetes"
                        + (carga == capacidad ? " [LLENO]" : ""));
                manager.getControl().sleep(2000);
                repartir(paquetes);

                status = RepartidorStatus.REGRESANDO;
                manager.log(nombre + " regresando al centro");
                manager.getControl().sleep(1500);
            } catch (InterruptedException e) {
                break;
            }
        }
        status = RepartidorStatus.FUERA_DE_SERVICIO;
    }

    private void cargar(ListaEnlazada<Paquete> paquetes, Paquete p) {
        p.setStatus(PaqueteStatus.EN_REPARTO);
        paquetes.agregar(p);
        carga = paquetes.size();
        manager.log(p + " asignado a " + nombre + " (" + carga + "/" + capacidad + ")");
    }

    private void repartir(ListaEnlazada<Paquete> paquetes) throws InterruptedException {
        while (!paquetes.isVacia()) {
            int i = 0;
            while (i < paquetes.size()) {
                Paquete p = paquetes.obtener(i);
                if (p.getStatus() == PaqueteStatus.NUEVO_INTENTO)
                    p.setStatus(PaqueteStatus.EN_REPARTO);
                status = RepartidorStatus.ENTREGANDO;
                manager.getControl().sleep(1000);
                if (rd.nextInt(100) < 40) {
                    p.registrarIntento();
                    p.setStatus(PaqueteStatus.NUEVO_INTENTO);
                    manager.log(p + " intento " + p.getAttempts() + " → Cliente ausente");
                    if (p.getAttempts() >= maxAttempts) {
                        p.setStatus(PaqueteStatus.DEVUELTO);
                        paquetes.eliminar(i);
                        manager.log(p + " → DEVUELTO");
                        manager.getStats().registrarDevuelto();
                        manager.getReturnedList().put(p);
                    } else {
                        i++;
                    }
                } else {
                    p.setStatus(PaqueteStatus.ENTREGADO);
                    paquetes.eliminar(i);
                    entregados++;
                    manager.getStats().registrarEntrega(p);
                    manager.log(p + " entregado por " + nombre);
                    manager.getDeliveredList().put(p);
                }
                carga = paquetes.size();
                status = RepartidorStatus.EN_RUTA;
            }
        }
    }

    //Getters
    public int getIdRepartidor() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public int getCapacidad() {
        return capacidad;
    }
    public int getRuta() {
        return ruta;
    }
    public RepartidorStatus getStatus() {
        return status;
    }
    public int getEntregados() {
        return entregados;
    }
    public int getCarga() {
        return carga;
    }
}
