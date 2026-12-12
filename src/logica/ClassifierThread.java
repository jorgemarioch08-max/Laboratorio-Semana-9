package logica;

import modelo.Paquete;
import modelo.PaqueteStatus;

import java.util.Random;

public class ClassifierThread extends Thread {
    private int numero;
    private LogisticaManager manager;
    private Random rd;
    private volatile Paquete actual;

    public ClassifierThread(int numero, LogisticaManager manager) {
        this.numero = numero;
        this.manager = manager;
        rd = new Random();
    }

    @Override
    public void run() {
        while (manager.isRunning()) {
            try {
                Paquete p = manager.getStoredList().take();
                manager.getControl().checkPausa();
                actual = p;
                p.setStatus(PaqueteStatus.CLASIFICANDO);
                manager.log(p + " tomado por Clasificador-" + numero);
                manager.getControl().sleep(1500 + rd.nextInt(1000));
                p.setRuta(asignarRuta(p.getCity()));
                p.setStatus(PaqueteStatus.CLASIFICADO);
                actual = null;
                manager.log(p + " clasificado → Ruta " + p.getRuta());
                manager.getClassificationList().put(p);
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    private int asignarRuta(String ciudad) {
        switch (ciudad) {
            case "San Pedro Sula":
            case "Choloma":
                return 1;
            case "Villanueva":
            case "Puerto Cortés":
                return 2;
            case "La Lima":
            case "El Progreso":
                return 3;
            default:
                return 4;
        }
    }

    public Paquete getActual() {
        return actual;
    }

    public int getNumero() {
        return numero;
    }
}
