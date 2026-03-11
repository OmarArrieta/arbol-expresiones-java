package arbolBinarioExpresiones;

import java.util.*;

// Clase que se encarga de construir y manejar el árbol de expresión
public class ArbolExpresion {

    Nodo raiz;

    // Método que construye el árbol a partir de una expresión en posfijo
    public Nodo construirDesdePosfija(String exp) {

        // Se crea una pila para almacenar los nodos temporalmente
        Stack<Nodo> pila = new Stack<>();

        // Se separa la expresión por espacios para obtener cada token
        String[] tokens = exp.split(" ");

        for (String token : tokens) {

            // Si el token es un número, se crea un nodo hoja
            if (token.matches("\\d+")) {

                // Se inserta el número directamente en la pila
                pila.push(new Nodo(token));

            }

            else {

                // Si el token es un operador (+, -, *, /)

                // Se crea el nodo operador
                Nodo nodo = new Nodo(token);

                // Se sacan los dos últimos nodos de la pila
                Nodo derecho = pila.pop();
                Nodo izquierdo = pila.pop();

                // Se asignan como hijos del operador
                nodo.derecho = derecho;
                nodo.izquierdo = izquierdo;

                // Se vuelve a insertar el nuevo subárbol en la pila
                pila.push(nodo);

            }

        }

        // El último nodo en la pila es la raíz del árbol
        raiz = pila.pop();
        return raiz;
    }

    // Método que evalúa el árbol de expresión
    public int evaluar(Nodo nodo) {

        // Si el nodo es un número se devuelve su valor
        if (nodo.izquierdo == null && nodo.derecho == null) {
            return Integer.parseInt(nodo.valor);
        }

        // Se evalúan recursivamente los subárboles
        int izq = evaluar(nodo.izquierdo);
        int der = evaluar(nodo.derecho);

        // Se aplica la operación correspondiente
        switch (nodo.valor) {

            case "+": return izq + der;
            case "-": return izq - der;
            case "*": return izq * der;
            case "/": return izq / der;

        }

        return 0;
    }


    // Método para mostrar el árbol de forma visual
    public void mostrarArbol(Nodo nodo, int nivel) {

        if (nodo != null) {

            // Primero se muestra el subárbol derecho
            mostrarArbol(nodo.derecho, nivel + 1);

            // Se imprimen espacios según el nivel del nodo
            for (int i = 0; i < nivel; i++) {
                System.out.print("   ");
            }

            // Se imprime el valor del nodo
            System.out.println(nodo.valor);

            // Luego se muestra el subárbol izquierdo
            mostrarArbol(nodo.izquierdo, nivel + 1);

        }
    }
}