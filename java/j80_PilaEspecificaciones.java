import java.util.Stack;
/*
Una pila (stack) es una estructura lineal que sigue 
la regla LIFO (Last In, First Out): el último elemento 
en entrar es el primero en salir, igual que una pila de 
platos o de libros.
Sus operaciones fundamentales son:
- push(x): coloca un elemento en la cima (tope) de la pila.
- pop(): saca y devuelve el elemento que está en la cima.
- peek() / top(): consulta el elemento de la cima sin sacarlo.
- isEmpty(): indica si la pila no tiene elementos.
*/
public class j80_PilaEspecificaciones {
    public static void main(String[] args) {
        Stack<String> pila = new Stack<>();

        System.out.println("¿Está vacía al inicio? " + pila.isEmpty());

        // Apilamos (push): entran en orden A -> B -> C
        pila.push("Plato A");
        System.out.println(pila.peek());
        pila.push("Plato B");
        System.out.println(pila.peek());
        pila.push("Plato C");
        System.out.println(pila.peek());

        // Consultamos la cima sin retirarla (peek)
        System.out.println("Elemento en la cima (peek): " + pila.peek());

        // Desapilamos (pop): sale primero el último que entró ("Plato C")
        System.out.println("Sacamos (pop): " + pila.pop());
        System.out.println("Sacamos (pop): " + pila.pop());
        System.out.println("Ahora en la cima queda: " + pila.peek());
        System.out.println("¿Está vacía ahora? " + pila.isEmpty());
    }
}