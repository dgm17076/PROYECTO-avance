public class Pila<T> {
    private Nodo<T> tope;

    public void push(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.sig = tope;
        tope = nuevo;
    }

    public T pop() {
        if (tope == null) return null;
        T dato = tope.dato;
        tope = tope.sig;
        return dato;
    }

    public T peek() {
        return (tope == null) ? null : tope.dato;
    }

    public boolean isEmpty() {
        return tope == null;
    }

    public void print() {
        Nodo<T> aux = tope;
        while (aux != null) {
            System.out.println("- " + aux.dato);
            aux = aux.sig;
        }
    }
}