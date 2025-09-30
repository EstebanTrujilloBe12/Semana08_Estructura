public class ColaCircular {
    private int[] arreglo;
    private int frente;
    private int final_;
    private int tamano;
    private final int capacidad;

    public ColaCircular(int capacidad) {
        this.capacidad = capacidad;
        this.arreglo = new int[capacidad];
        this.frente = 0;
        this.final_ = -1;
        this.tamano = 0;
    }

    public boolean encolar(int elemento) {
        if (estaLlena()) {
            return false;
        }
        final_ = (final_ + 1) % capacidad;
        arreglo[final_] = elemento;
        tamano++;
        return true;
    }

    public Integer desencolar() {
        if (estaVacia()) {
            return null;
        }
        int elemento = arreglo[frente];
        frente = (frente + 1) % capacidad;
        tamano--;
        return elemento;
    }

    public Integer primero() {
        return estaVacia() ? null : arreglo[frente];
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public boolean estaLlena() {
        return tamano == capacidad;
    }

    public int tamano() {
        return tamano;
    }
}
