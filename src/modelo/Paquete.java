package modelo;

public class Paquete {
    private String code;
    private String client;
    private String address;
    private String city;
    private double weight;
    private Priority priority;
    private PaqueteStatus status;
    private int ruta;
    private int attempts;
    private long creado;

    public Paquete(String code, String client, String address, String city, double weight, Priority priority) {
        this.code = code;
        this.client = client;
        this.address = address;
        this.city = city;
        this.weight = weight;
        this.priority = priority;
        status = PaqueteStatus.RECIBIDO;
        ruta = 0;
        attempts = 0;
        creado = System.currentTimeMillis();
    }

    public boolean setStatus(PaqueteStatus nuevo) {
        if (!status.canChangeTo(nuevo)) {
            return false;
        }
        status = nuevo;
        return true;
    }

    public void registrarIntento() {
        attempts++;
    }

    //Setters
    public void setRuta(int ruta) {
        this.ruta = ruta;
    }

    //Getters
    public String getCode() {
        return code;
    }
    public String getClient() {
        return client;
    }
    public String getAddress() {
        return address;
    }
    public String getCity() {
        return city;
    }
    public double getWeight() {
        return weight;
    }
    public Priority getPriority() {
        return priority;
    }
    public PaqueteStatus getStatus() {
        return status;
    }
    public int getRuta() {
        return ruta;
    }
    public long getCreado() {
        return creado;
    }
    public int getAttempts() {
        return attempts;
    }

    public String getInfo() {
        return "Código: " + code + "\nCliente: " + client + "\nDirección: " + address + "\nCiudad: " + city
                + "\nPeso: " + weight + " kg\nPrioridad: " + priority + "\nEstado: " + status
                + "\nRuta: " + (ruta == 0 ? "-" : "R0" + ruta) + "\nIntentos: " + attempts;
    }

    @Override
    public String toString() {
        return code;
    }
}
