//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Ejemplo de uso de la Pila
        System.out.println("=== Ejemplo de Pila ===");
        PilaEnteros pila = new PilaEnteros();
        pila.push(1);
        pila.push(2);
        pila.push(3);
        System.out.println("Elemento superior: " + pila.peek());
        System.out.println("Extrayendo elementos:");
        while (!pila.estaVacia()) {
            System.out.println(pila.pop());
        }

        // Ejemplo de uso de la Cola de Cadenas
        System.out.println("\n=== Ejemplo de Cola de Cadenas ===");
        ColaCadenas cola = new ColaCadenas();
        cola.encolar("Primero");
        cola.encolar("Segundo");
        cola.encolar("Tercero");
        System.out.println("Primer elemento: " + cola.primero());
        System.out.println("Extrayendo elementos:");
        while (!cola.estaVacia()) {
            System.out.println(cola.desencolar());
        }

        // Ejemplo de uso de la Cola Circular
        System.out.println("\n=== Ejemplo de Cola Circular ===");
        ColaCircular colaCircular = new ColaCircular(3);
        System.out.println("Encolando elementos:");
        System.out.println("Encolar 1: " + colaCircular.encolar(1));
        System.out.println("Encolar 2: " + colaCircular.encolar(2));
        System.out.println("Encolar 3: " + colaCircular.encolar(3));
        System.out.println("Encolar 4 (cola llena): " + colaCircular.encolar(4));

        System.out.println("\nExtrayendo elementos:");
        while (!colaCircular.estaVacia()) {
            System.out.println(colaCircular.desencolar());
        }
    }
}