package arbolBinarioExpresiones;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Se solicita al usuario ingresar una expresión en notación infija
        System.out.println("Ingrese expresión infija (con espacios):");
        String infija = sc.nextLine();

        // Se crea un objeto de la clase Conversor
        // Este objeto se encargará de convertir la expresión infija a posfija
        Conversor conv = new Conversor();

        // Se llama al método infijoAPosfijo para realizar la conversión
        String posfija = conv.infijoAPosfijo(infija);

        // Se muestra la expresión ya convertida a notación posfija
        System.out.println("Posfija: " + posfija);

        // Se crea un objeto de la clase ArbolExpresion
        // Este se encargará de construir y manejar el árbol de expresión
        ArbolExpresion arbol = new ArbolExpresion();

        // Se construye el árbol de expresión a partir de la expresión posfija
        Nodo raiz = arbol.construirDesdePosfija(posfija);

        System.out.println("\nÁrbol de expresión:\n");

        // Se imprime el árbol de expresión de forma visual
        arbol.mostrarArbol(raiz, 0);

        // Se evalúa el árbol para calcular el resultado de la expresión
        int resultado = arbol.evaluar(raiz);

        System.out.println("\nResultado: " + resultado);

    }

}