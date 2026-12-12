package org.example;

import java.util.Random;
import java.util.Scanner;

public class ActividadArreglos {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // 1. Declaración e inicialización de un arreglo de 10 enteros aleatorios (1 al 50)
        int[] numeros = new int[10];
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(50) + 1;
        }

        // 2. Recorrido usando bucle for clásico
        System.out.println("=== Recorrido con FOR clásico ===");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Índice [" + i + "] = " + numeros[i]);
        }

        // 2. Recorrido usando bucle for-each
        System.out.println("\n=== Recorrido con FOR-EACH ===");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();

        // 4. Búsqueda lineal (la hacemos antes de modificar los valores originales)
        System.out.print("\nIngresa un número a buscar en el arreglo: ");
        int objetivo = scanner.nextInt();
        int posicion = busquedaLineal(numeros, objetivo);
        if (posicion != -1) {
            System.out.println("Valor encontrado en el índice: " + posicion);
        } else {
            System.out.println("El valor no se encuentra en el arreglo.");
        }

        // 3. Modificación: Cambiar todos los valores impares por cero
        System.out.println("\n=== Reemplazando impares por 0 ===");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 != 0) {
                numeros[i] = 0;
            }
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // 3. Modificación: Multiplicar todos los valores por su índice
        System.out.println("\n=== Multiplicando cada valor por su índice ===");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = numeros[i] * i;
            System.out.println("Índice [" + i + "] = " + numeros[i]);
        }
    }

    public static int busquedaLineal(int[] arreglo, int objetivo) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == objetivo) {
                return i;
            }
        }
        return -1;
    }
}