public class Cola<T> {
    private Nodo<T> inicio;
    private Nodo<T> fin;

    public void enqueue(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fin == null) {
            inicio = fin = nuevo;
            return;
        }
        fin.sig = nuevo;
        fin = nuevo;
    }

    public T dequeue() {
        if (inicio == null) return null;
        T dato = inicio.dato;
        inicio = inicio.sig;
        if (inicio == null) fin = null;
        return dato;
    }

    public T front() {
        return (inicio == null) ? null : inicio.dato;
    }

    public boolean isEmpty() {
        return inicio == null;
    }

    public void print() {
        Nodo<T> aux = inicio;
        while (aux != null) {
            System.out.println("- " + aux.dato);
            aux = aux.sig;
        }
    }
}