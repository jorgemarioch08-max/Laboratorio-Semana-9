package logica;

import java.text.SimpleDateFormat;
import java.util.Date;

public class LogisticaManager {
    public static final int CLASIFICADORES = 3;
    public static final int EMPAQUETADORES = 2;
    public static final int[] CAPACIDADES = {5, 4, 6, 5};

    private LogListener listener;
    private PauseControl control;
    private Statistics stats;
    private volatile boolean running;
    private Thread[] hilos;

    private ZoneList receptionList;
    private ZoneList storedList;
    private ZoneList classificationList;
    private ClassifierThread[] clasificadores;
    private ZoneList packagingList;
    private PackagerThread[] empaquetadores;
    private ZoneList dispatchList;

    private DeliveryThread[] repartidores;
    private ZoneList deliveredList;
    private ZoneList returnedList;

    public LogisticaManager(LogListener listener) {
        this.listener = listener;
        control = new PauseControl();
        stats = new Statistics();
        receptionList = new ZoneList("Recepción", 10);
        storedList = new ZoneList("Almacén", 20);
        classificationList = new ZoneList("Clasificación", 10);
        packagingList = new ZoneList("Empaquetado", 8);
        dispatchList = new ZoneList("Expedición", 15);
        deliveredList = new ZoneList("Entregados", Integer.MAX_VALUE);
        returnedList = new ZoneList("Devueltos", Integer.MAX_VALUE);
    }

    public void iniciar() {
        if (running)
            return;
        running = true;
        clasificadores = new ClassifierThread[CLASIFICADORES];
        for (int i = 0; i < clasificadores.length; i++)
            clasificadores[i] = new ClassifierThread(i+1, this);
        empaquetadores = new PackagerThread[EMPAQUETADORES];
        for (int i = 0; i < empaquetadores.length; i++)
            empaquetadores[i] = new PackagerThread(i+1, this);
        repartidores = new DeliveryThread[CAPACIDADES.length];
        for (int i = 0; i < repartidores.length; i++)
            repartidores[i] = new DeliveryThread(i+1, CAPACIDADES[i], i+1, this);
        hilos = new Thread[3 + clasificadores.length + empaquetadores.length + repartidores.length];
        hilos[0] = new ReceptionThread(this);
        hilos[1] = new StorageThread(this);
        hilos[2] = new DispatchThread(this);
        for (int i = 0; i < clasificadores.length; i++)
            hilos[3 + i] = clasificadores[i];
        for (int i = 0; i < empaquetadores.length; i++)
            hilos[3 + clasificadores.length + i] = empaquetadores[i];
        for (int i = 0; i < repartidores.length; i++)
            hilos[3 + clasificadores.length + empaquetadores.length + i] = repartidores[i];
        for (int i = 0; i < hilos.length; i++)
            hilos[i].start();
        log("Simulación iniciada");
    }

    public void pausar() {
        control.pause();
        log("Simulación en pausa");
    }

    public void reanudar() {
        control.resume();
        log("Simulación reanudada");
    }

    public void detener() {
        if (!running)
            return;
        running = false;
        control.resume();
        for (int i = 0; i < hilos.length; i++)
            hilos[i].interrupt();
        log("Simulación detenida");
    }

    public void reiniciar() {
        if (running) {
            running = false;
            control.resume();
            for (int i = 0; i < hilos.length; i++)
                hilos[i].interrupt();
            for (int i = 0; i < hilos.length; i++) {
                try {
                    hilos[i].join(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }
        receptionList.limpiar();
        storedList.limpiar();
        classificationList.limpiar();
        packagingList.limpiar();
        dispatchList.limpiar();
        deliveredList.limpiar();
        returnedList.limpiar();
        stats.reiniciar();
        iniciar();
    }

    public void log(String mensaje) {
        String hora = new SimpleDateFormat("HH:mm:ss").format(new Date());
        listener.registrar(hora + " | " + mensaje);
    }

    //Getters
    public boolean isRunning() {
        return running;
    }
    public PauseControl getControl() {
        return control;
    }
    public ZoneList getReceptionList() {
        return receptionList;
    }
    public ZoneList getStoredList() {
        return storedList;
    }
    public ZoneList getClassificationList() {
        return classificationList;
    }
    public ClassifierThread[] getClasificadores() {
        return clasificadores;
    }
    public ZoneList getPackagingList() {
        return packagingList;
    }
    public PackagerThread[] getEmpaquetadores() {
        return empaquetadores;
    }
    public ZoneList getDispatchList() {
        return dispatchList;
    }

    public DeliveryThread[] getRepartidores() {
        return repartidores;
    }

    public ZoneList getDeliveredList() {
        return deliveredList;
    }

    public ZoneList getReturnedList() {
        return returnedList;
    }

    public Statistics getStats() {
        return stats;
    }
}
