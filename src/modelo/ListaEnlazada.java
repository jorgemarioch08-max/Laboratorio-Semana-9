package modelo;

public class ListaEnlazada<T> {
    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int size;

    public ListaEnlazada() {
        cabeza = null;
        cola = null;
        size = 0;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<T>(dato);
        if (isVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.setNext(nuevo);
            cola = nuevo;
        }
        size++;
    }

    public String recorrer() {
        String txt = "";

        Nodo<T> actual = cabeza;
        while (actual != null) {
            txt += actual.getDato();
            if (actual.getNext() != null) {
                txt += ", ";
            }
            actual = actual.getNext();
        }

        return txt;
    }

    public int size() {
        return size;
    }

    public boolean isVacia() {
        return size == 0;
    }
}
