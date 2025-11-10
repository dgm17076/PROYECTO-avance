public class Nodo<T> {
    T dato;
    Nodo<T> sig;

    public Nodo(T d) {
        this.dato = d;
        this.sig = null;
    }
}