package logica;

import java.text.SimpleDateFormat;
import java.util.Date;

public class LogisticaManager {
    public static final int CLASIFICADORES = 3;

    private LogListener listener;
    private PauseControl control;
    private volatile boolean running;
    private Thread[] hilos;

    private ZoneList receptionList;
    private ZoneList storedList;
    private ZoneList classificationList;
    private ClassifierThread[] clasificadores;

    public LogisticaManager(LogListener listener) {
        this.listener = listener;
        control = new PauseControl();
        receptionList = new ZoneList("Recepción", 10);
        storedList = new ZoneList("Almacén", 20);
        classificationList = new ZoneList("Clasificación", 10);
    }

    public void iniciar() {
        if (running)
            return;
        running = true;
        clasificadores = new ClassifierThread[CLASIFICADORES];
        for (int i = 0; i < clasificadores.length; i++)
            clasificadores[i] = new ClassifierThread(i+1, this);
        hilos = new Thread[2 + clasificadores.length];
        hilos[0] = new ReceptionThread(this);
        hilos[1] = new StorageThread(this);
        for (int i = 0; i < clasificadores.length; i++)
            hilos[2 + i] = clasificadores[i];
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

    public void log(String mensaje) {
        String hora = new SimpleDateFormat("HH:mm:ss").format(new Date());
        listener.registrar(hora + " | " + mensaje);
    }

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
}
