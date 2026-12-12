package logica;

import modelo.Paquete;
import modelo.Priority;
import java.util.Random;

public class ReceptionThread extends Thread {
    private LogisticaManager manager;
    private Random rd;
    private int contador;

    private static final String[] clientes = {"Carlos López", "Ana Ruiz", "María Pérez", "Jorge Gómez", "Lucía Torres",
            "Pedro Díaz", "Sofía Martín", "Luis Romero", "Elena Navarro", "Diego Castro"};
    private static final String[] calles = {"Bulevar del Norte", "Bulevar del Sur", "Av. Circunvalación",
            "Bulevar Morazán", "Av. Juan Pablo II", "Bulevar Los Próceres", "Av. San Isidro", "Calle Real"};
    private static final String[] ciudades = {"San Pedro Sula", "Choloma", "Villanueva", "Puerto Cortés",
            "La Lima", "El Progreso", "Tegucigalpa", "La Ceiba"};

    public ReceptionThread(LogisticaManager  manager) {
        this.manager = manager;
        rd = new Random();
        contador = 0;
    }

    @Override
    public void run() {
        while (manager.isRunning()) {
            try {
                manager.getControl().sleep(1000 + rd.nextInt(1500));
                Paquete p = generar();
                manager.getReceptionList().put(p);
                manager.getStats().registrarGenerado();
                manager.log(p + " recibido (" + p.getPriority() + ", " + p.getCity() + ")");
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    private Paquete generar() {
        contador++;
        String code = "PKG-" + (contador < 10 ? "00" : contador < 100 ? "0" : "") + contador;
        String cliente = clientes[rd.nextInt(clientes.length)];
        String direccion = calles[rd.nextInt(calles.length)] + " " + (1 + rd.nextInt(200));
        String ciudad = ciudades[rd.nextInt(ciudades.length)];
        double peso = Math.round((0.5 + rd.nextDouble() * 7.5) * 10) / 10.0;
        Priority prioridad = Priority.values()[rd.nextInt(Priority.values().length)];
        return new Paquete(code, cliente, direccion, ciudad, peso, prioridad);
    }
}
