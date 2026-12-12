package logica;

import modelo.Paquete;
import modelo.PaqueteStatus;

public class StorageThread extends Thread {
    private LogisticaManager manager;

    public StorageThread(LogisticaManager manager) {
        this.manager = manager;
    }

    @Override
    public void run() {
        while (manager.isRunning()) {
            try {
                Paquete p = manager.getReceptionList().take();
                manager.getControl().sleep(800);
                p.setStatus(PaqueteStatus.ALMACENADO);
                manager.getStoredList().put(p);
                manager.log(p + " almacenado");
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
