package logica;

import modelo.Paquete;

public class Statistics {
    private int generados;
    private int entregados;
    private int devueltos;
    private long tiempoTotal;

    public synchronized void registrarGenerado() {
        generados++;
    }

    public synchronized void registrarEntrega(Paquete p) {
        entregados++;
        tiempoTotal+=System.currentTimeMillis() - p.getCreado();
    }

    public synchronized void registrarDevuelto() {
        devueltos++;
    }

    public synchronized void reiniciar() {
        generados = 0;
        entregados = 0;
        devueltos = 0;
        tiempoTotal = 0;
    }

    public synchronized String reporte(LogisticaManager manager) {
        int pendientes = manager.getReceptionList().size() + manager.getStoredList().size();
        int enProceso = generados - entregados - devueltos - pendientes;
        double promedio = entregados == 0 ? 0 : Math.round(tiempoTotal / (double) entregados / 100) / 10.0;
        String txt = "Paquetes generados:   " + generados
                + "\nEntregados:           " + entregados
                + "\nDevueltos:            " + devueltos
                + "\nEn proceso:           " + enProceso
                + "\nPendientes:           " + pendientes
                + "\n\nTiempo promedio:      " + promedio + " s\n";
        DeliveryThread[] repartidores = manager.getRepartidores();
        for (int i = 0; i < LogisticaManager.CAPACIDADES.length; i++)
            txt+="\nRepartidor " + (i+1) + ":         " + (repartidores == null ? 0 : repartidores[i].getEntregados());
        return txt;
    }
}
