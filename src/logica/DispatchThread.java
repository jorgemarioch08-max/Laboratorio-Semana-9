package logica;

import modelo.Paquete;
import modelo.PaqueteStatus;

public class DispatchThread extends Thread {
    private LogisticaManager manager;

    public DispatchThread(LogisticaManager manager) {
        this.manager = manager;
    }

    @Override
    public void run() {
        while (manager.isRunning()) {
            try {
                Paquete p = manager.getPackagingList().take();
                manager.getControl().sleep(500);
                p.setStatus(PaqueteStatus.EN_EXPEDICION);
                manager.log(p + " en expedición - Ruta " + p.getRuta());
                manager.getDispatchList().put(p);
            } catch (InterruptedException e) {
                break;
            }
        }
    }


}
