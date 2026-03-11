package arbolBinarioExpresiones;

import java.util.*;

// Clase encargada de convertir expresiones en notación infija a notación posfija
public class Conversor {

    // Método que devuelve la prioridad de un operador
    // Esto permite saber qué operador debe evaluarse primero
    private int prioridad(String op) {

        switch (op) {
            case "+":
            case "-":
                return 1;

            case "*":
            case "/":
                return 2;

            case "^":
                return 3;
        }

        // Si no es un operador conocido
        return 0;
    }

    // Método que convierte una expresión infija a posfija
    public String infijoAPosfijo(String exp) {

        // StringBuilder se usa para construir la salida eficientemente
        StringBuilder salida = new StringBuilder();

        // Pila para almacenar operadores temporalmente
        Stack<String> pila = new Stack<>();

        // Se separa la expresión en tokens usando espacios
        String[] tokens = exp.split(" ");

        for (String token : tokens) {

            // Si el token es un número
            if (token.matches("\\d+")) {

                // Se agrega directamente a la salida
                salida.append(token).append(" ");

            }

            // Si es un paréntesis de apertura
            else if (token.equals("(")) {

                // Se guarda en la pila
                pila.push(token);

            }

            // Si es un paréntesis de cierre
            else if (token.equals(")")) {

                // Se sacan operadores de la pila hasta encontrar "("
                while (!pila.peek().equals("(")) {

                    salida.append(pila.pop()).append(" ");

                }

                // Se elimina el "(" de la pila
                pila.pop();
            }

            // Si es un operador
            else {

                // Mientras haya operadores en la pila con mayor o igual prioridad
                while (!pila.isEmpty() && prioridad(token) <= prioridad(pila.peek())) {

                    // Se pasan a la salida
                    salida.append(pila.pop()).append(" ");

                }

                // Finalmente se inserta el operador actual en la pila
                pila.push(token);

            }

        }

        // Al terminar el recorrido se vacía la pila
        while (!pila.isEmpty()) {

            salida.append(pila.pop()).append(" ");

        }

        // Se devuelve la expresión convertida a posfija
        return salida.toString();
    }

}