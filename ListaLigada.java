public class ListaLigada<T> {
    private Nodo<T> cabeza;

    public void insert(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        Nodo<T> aux = cabeza;
        while (aux.sig != null) {
            aux = aux.sig;
        }
        aux.sig = nuevo;
    }

    public boolean delete(T dato) {
        if (cabeza == null) return false;

        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.sig;
            return true;
        }

        Nodo<T> aux = cabeza;
        while (aux.sig != null) {
            if (aux.sig.dato.equals(dato)) {
                aux.sig = aux.sig.sig;
                return true;
            }
            aux = aux.sig;
        }
        return false;
    }

    public boolean find(T dato) {
        Nodo<T> aux = cabeza;
        while (aux != null) {
            if (aux.dato.equals(dato)) return true;
            aux = aux.sig;
        }
        return false;
    }

    public void print() {
        Nodo<T> aux = cabeza;
        while (aux != null) {
            System.out.println("- " + aux.dato);
            aux = aux.sig;
        }
    }
}