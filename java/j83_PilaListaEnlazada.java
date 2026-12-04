public class j83_PilaListaEnlazada {

    // Cada elemento de la pila es un nodo con su valor 
    // y un enlace al siguiente nodo
    private static class Nodo {
        int dato;
        Nodo siguiente;

        Nodo(int dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    // Referencia al nodo que está en la cima de la pila
    private Nodo cima;

    public j83_PilaListaEnlazada() {
        cima = null; // Lista/pila vacía al inicio
    }

    public boolean estaVacia() {
        return cima == null;
    }

    // Apila creando un nuevo nodo y haciéndolo la nueva cima
    public void push(int valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = cima; // Enlaza hacia lo que antes era la cima
        cima = nuevo;           // Actualiza la cima
    }

    // Desapila devolviendo el valor de la cima y 
    // moviendo la cima al siguiente nodo
    public int pop() {
        if (estaVacia()) {
            System.out.println("La pila está vacía, no se puede hacer pop.");
            return -1;
        }
        int valor = cima.dato;
        cima = cima.siguiente;
        return valor;
    }

    // Consulta el valor en la cima sin retirarlo
    public int peek() {
        if (estaVacia()) {
            System.out.println("La pila está vacía.");
            return -1;
        }
        return cima.dato;
    }

    public static void main(String[] args) {
        j83_PilaListaEnlazada pila = new j83_PilaListaEnlazada();

        pila.push(5);
        pila.push(15);
        pila.push(25);

        System.out.println("Cima actual (peek): " + pila.peek()); // 25
        System.out.println("Sacamos (pop): " + pila.pop());        // 25
        System.out.println("Sacamos (pop): " + pila.pop());        // 15
        System.out.println("Nueva cima (peek): " + pila.peek());  // 5
        System.out.println("¿Está vacía? " + pila.estaVacia());    // false
    }
}
