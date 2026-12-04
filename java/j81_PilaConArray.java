/*
Índice del arreglo:   [ 0 ]   [ 1 ]   [ 2 ]
Contenido inicial:    [   ]   [   ]   [   ]

datos: Es el arreglo donde guardamos los números.
tope: Es un marcador (un número entero) que dice 
en qué casilla está el último elemento agregado.

Cuando la pila está vacía empieza en -1 (índice).
*/

public class j81_PilaConArray {
    private int[] datos;
    private int tope;

    public j81_PilaConArray(int capacidad) {
        datos = new int[capacidad];
        tope = -1; // -1 indica pila vacía
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == datos.length - 1;
    }

    public void push(int valor) {
        if (estaLlena()) {
            System.out.println("Pila llena, no se puede insertar: " + valor);
            return;
        }
        tope++;
        datos[tope] = valor;
    }

    public int pop() {
        if (estaVacia()) {
            System.out.println("Pila vacía, no se puede sacar elemento.");
            return -1;
        }
        int valor = datos[tope];
        tope--;
        return valor;
    }

    public int peek() {
        if (estaVacia()) {
            System.out.println("Pila vacía.");
            return -1;
        }
        return datos[tope];
    }

    public static void main(String[] args) {
        j81_PilaConArray pila = new j81_PilaConArray(3);

        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40); // Supera la capacidad de 3

        System.out.println("Cima actual: " + pila.peek());
        System.out.println("Pop: " + pila.pop());
        System.out.println("Pop: " + pila.pop());
        System.out.println("Cima actual: " + pila.peek());
    }
}