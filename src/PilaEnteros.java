import java.util.ArrayDeque;

public class PilaEnteros {
    private ArrayDeque<Integer> pila;

    public PilaEnteros() {
        pila = new ArrayDeque<>();
    }

    public void push(Integer elemento) {
        pila.push(elemento);
    }

    public Integer pop() {
        return pila.isEmpty() ? null : pila.pop();
    }

    public Integer peek() {
        return pila.isEmpty() ? null : pila.peek();
    }

    public boolean estaVacia() {
        return pila.isEmpty();
    }

    public int tamano() {
        return pila.size();
    }
}

