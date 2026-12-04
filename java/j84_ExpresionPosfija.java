import java.util.Stack;
/*
expresiones en notación posfija 
(también llamada postfija o polaca inversa), 
donde los operadores van después de sus 
operandos. Por ejemplo:
3 4 + 2 *
 */
public class j84_ExpresionPosfija {

    public static int evaluarPosfija(String expresion) {
        Stack<Integer> pila = new Stack<>();
        String[] tokens = expresion.trim().split("\\s+");

        for (String token : tokens) {
            if (esOperador(token)) {
                // Ojo con el orden: el primer pop es el operando DERECHO (b)
                // y el segundo pop es el operando IZQUIERDO (a)
                int b = pila.pop();
                int a = pila.pop();

                int resultado = aplicarOperador(a, b, token);
                pila.push(resultado);
            } else {
                pila.push(Integer.parseInt(token));
            }
        }

        return pila.pop();
    }

    private static boolean esOperador(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/");
    }

    private static int aplicarOperador(int a, int b, String op) {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                return a / b;
            default:
                throw new IllegalArgumentException("Operador no válido: " + op);
        }
    }

    public static void main(String[] args) {
        // Equivale a (3 + 4) * 2 = 14
        String expr1 = "3 4 + 2 *";
        System.out.println("Expresión posfija: " + expr1 + " -> Resultado: " + evaluarPosfija(expr1));

        // Equivale a 10 - (4 / 2) = 8
        String expr2 = "10 4 2 / -";
        System.out.println("Expresión posfija: " + expr2 + " -> Resultado: " + evaluarPosfija(expr2));
    }
}