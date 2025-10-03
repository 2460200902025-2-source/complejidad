package Complejidad;

import java.util.Arrays;

public class algoritmos {

    public static class Fibonacci {

        // Iterativo O(n)
        public static int fibIterativo(int n) {
            if (n <= 1) return n;
            int a = 0, b = 1;
            for (int i = 2; i <= n; i++) {
                int temp = a + b;
                a = b;
                b = temp;
            }
            return b;
        }

        // Memoization O(n)
        public static int fibMemoization(int n) {
            int[] memo = new int[n + 1];
            return fibMemoHelper(n, memo);
        }

        private static int fibMemoHelper(int n, int[] memo) {
            if (n <= 1) return n;
            if (memo[n] != 0) return memo[n];
            memo[n] = fibMemoHelper(n - 1, memo) + fibMemoHelper(n - 2, memo);
            return memo[n];
        }

        // Exponencial O(2^n)
        public static int fibExponencial(int n) {
            if (n <= 1) return n;
            return fibExponencial(n - 1) + fibExponencial(n - 2);
        }
    }

    public static class AnalisisCasos {

        public static void algoritmoAdaptativo(int[] array) {
            System.out.println("Análisis adaptativo del arreglo:");
            if (array.length < 10) {
                System.out.println("Arreglo pequeño: uso algoritmo simple.");
                ComplejidadTemporal.bubbleSort(array);
            } else {
                System.out.println("Arreglo grande: uso sort eficiente.");
                Arrays.sort(array);
            }
            System.out.println("Arreglo ordenado: " + Arrays.toString(array));
        }
    }
}

