package org.example;

public class ActividadMatrices {
    public static void main(String[] args) {
        // 1. Declaración e inicialización de matriz 3x3 con valores del 1 al 9
        int[][] matriz = new int[3][3];
        int contador = 1;
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                matriz[fila][col] = contador++;
            }
        }

        // 2. Imprimir la matriz en forma de tabla
        System.out.println("=== Matriz 3x3 en forma de tabla ===");
        imprimirMatriz(matriz);

        // 2. Recorrerla por columnas
        System.out.println("\n=== Recorrido por columnas ===");
        for (int col = 0; col < matriz[0].length; col++) {
            System.out.print("Columna " + col + ": ");
            for (int fila = 0; fila < matriz.length; fila++) {
                System.out.print(matriz[fila][col] + " ");
            }
            System.out.println();
        }

        // 3. Sumar todos los elementos
        int sumaTotal = 0;
        for (int[] fila : matriz) {
            for (int valor : fila) {
                sumaTotal += valor;
            }
        }
        System.out.println("\n=== Suma total de elementos ===");
        System.out.println("Suma = " + sumaTotal);

        // 3. Intercambiar la primera fila (índice 0) con la última (índice 2)
        int[] filaTemporal = matriz[0];
        matriz[0] = matriz[matriz.length - 1];
        matriz[matriz.length - 1] = filaTemporal;

        System.out.println("\n=== Matriz tras intercambiar primera y última fila ===");
        imprimirMatriz(matriz);
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.printf("%3d ", valor);
            }
            System.out.println();
        }
    }
}