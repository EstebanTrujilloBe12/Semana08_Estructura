import java.util.LinkedList;

public class ColaCadenas {
    private LinkedList<String> cola;

    public ColaCadenas() {
        cola = new LinkedList<>();
    }

    public void encolar(String elemento) {
        cola.offer(elemento);
    }

    public String desencolar() {
        return cola.isEmpty() ? null : cola.poll();
    }

    public String primero() {
        return cola.isEmpty() ? null : cola.peek();
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }

    public int tamano() {
        return cola.size();
    }
}
