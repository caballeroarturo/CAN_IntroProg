import java.util.Vector;

/*
Sin tope manual ni desbordamiento por capacidad: 
El Vector lleva su propio tamaño (size()) y 
redimensiona su arreglo interno automáticamente 
cuando hace falta.

La cima es el final del Vector: push añade al final 
(add), peek mira el último elemento (lastElement()) 
y pop elimina y devuelve el último índice 
(remove(size() - 1)), respetando siempre el orden LIFO.
*/

public class j82_PilaDinamicaVector {
    private Vector<Integer> elementos;

    public j82_PilaDinamicaVector() {
        elementos = new Vector<>();
    }

    public boolean estaVacia() {
        return elementos.isEmpty();
    }

    // Agrega al final del vector, que funciona como la cima de la pila
    public void push(int valor) {
        elementos.add(valor);
    }

    // Saca y devuelve el último elemento agregado (LIFO)
    public int pop() {
        if (estaVacia()) {
            System.out.println("La pila está vacía, no se puede hacer pop.");
            return -1;
        }
        int ultimoIndice = elementos.size() - 1;
        return elementos.remove(ultimoIndice);
    }

    // Consulta la cima sin sacarla
    public int peek() {
        if (estaVacia()) {
            System.out.println("La pila está vacía.");
            return -1;
        }
        return elementos.lastElement();
    }

    public int tamano() {
        return elementos.size();
    }

    public static void main(String[] args) {
        j82_PilaDinamicaVector pila = new j82_PilaDinamicaVector();

        // Podemos meter muchos elementos sin declarar un límite fijo
        pila.push(100);
        pila.push(200);
        pila.push(300);
        pila.push(400);

        System.out.println("Tamaño actual: " + pila.tamano());
        System.out.println("Elemento en la cima (peek): " + pila.peek());

        System.out.println("Sacamos (pop): " + pila.pop());
        System.out.println("Sacamos (pop): " + pila.pop());
        System.out.println("Nueva cima (peek): " + pila.peek());
        System.out.println("Tamaño restante: " + pila.tamano());
    }
}
