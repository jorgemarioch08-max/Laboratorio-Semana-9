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

    public T obtener(int indice) {
        validarIndice(indice);
        return nodoEn(indice).getDato();
    }

    public T eliminar(int indice) {
        validarIndice(indice);
        Nodo<T> eliminado;
        if (indice == 0) {
            eliminado = cabeza;
            cabeza = cabeza.getNext();
            if (cabeza == null)
                cola = null;
        } else {
            Nodo<T> anterior = nodoEn(indice-1);
            eliminado = anterior.getNext();
            anterior.setNext(eliminado.getNext());
            if (eliminado == cola)
                cola = anterior;
        }
        size--;
        return eliminado.getDato();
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

    public void limpiar() {
        cabeza = null;
        cola = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isVacia() {
        return size == 0;
    }

    private Nodo<T> nodoEn(int indice) {
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++)
            actual = actual.getNext();
        return actual;
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= size)
            throw new IndexOutOfBoundsException("Indice " + indice + " fuera de rango (tamaño " + size + ")");
    }
}
