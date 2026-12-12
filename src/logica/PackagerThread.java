package logica;

import modelo.Paquete;
import modelo.PaqueteStatus;

public class PackagerThread extends Thread {
    private int numero;
    private LogisticaManager manager;
    private volatile Paquete current;

    public PackagerThread(int numero, LogisticaManager manager) {
        this.numero = numero;
        this.manager = manager;
    }

    @Override
    public void run() {
        while (manager.isRunning()) {
            try {
                Paquete p = manager.getClassificationList().take();
                manager.getControl().checkPausa();
                current = p;
                p.setStatus(PaqueteStatus.EMPAQUETANDO);
                manager.log(p + " tomado por Empaquetador-" + numero + " (" + p.getWeight() + " kg)");
                manager.getControl().sleep(tiempoEmpaquetado(p.getWeight()));
                p.setStatus(PaqueteStatus.EMPAQUETADO);
                current = null;
                manager.log(p + " empaquetado");
                manager.getPackagingList().put(p);
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    private int tiempoEmpaquetado(double peso) {
        if (peso <= 2)
            return 1000;
        if (peso <= 5)
            return 2000;
        return 3000;
    }

    //Getters
    public Paquete getCurrent() {
        return current;
    }
    public int getNumero() {
        return numero;
    }
}
