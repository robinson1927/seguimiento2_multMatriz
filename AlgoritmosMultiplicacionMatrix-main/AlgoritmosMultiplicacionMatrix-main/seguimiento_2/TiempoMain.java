package com.jhonmendez.seguimiento_2;

import java.util.Random;

public class TiempoMain {

    public class AnalisisAlgoritmos {

        public static void main(String[] args) {
            // 1. Definir el tamaño n (debe ser potencia de 2, por ejemplo: 2, 4, 8, 16, 64, 128)
            // Para pruebas iniciales usa 64. Para casos fuertes usa 256 o 512.
            int n = 64;

            System.out.println("--- Iniciando Pruebas de Multiplicación de Matrices ---");
            System.out.println("Tamaño de la matriz (n): " + n + "x" + n);

            // 2. Generar las dos matrices con números de 6 dígitos
            long[][] matrizA = generarMatriz(n);
            long[][] matrizB = generarMatriz(n);

            // ==========================================
            // PRUEBA DEL ALGORITMO 1: NaivOnArray
            // ==========================================
            // A. Tomar el tiempo de inicio
            long tiempoInicioNaiv = System.nanoTime();

            // B. Ejecutar el algoritmo
            long[][] resultadoNaiv = naivOnArray(matrizA, matrizB, n);

            // C. Tomar el tiempo final
            long tiempoFinNaiv = System.nanoTime();

            // D. Calcular la diferencia
            long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

            // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
            System.out.println("1. Tiempo NaivOnArray: "
                    + tiempoEjecucionNaiv + " nanosegundos ("
                    + (tiempoEjecucionNaiv / 1_000_000.0) + " ms)");

            // Aquí abajo harás lo mismo para el algoritmo 2, 3, etc...
        }

        /**
         * Algoritmo 1: Multiplicación clásica
         */
        public static long[][] naivOnArray(long[][] A, long[][] B, int n) {
            long[][] C = new long[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    C[i][j] = 0;
                    for (int k = 0; k < n; k++) {
                        C[i][j] += A[i][k] * B[k][j];
                    }
                }
            }
            return C;
        }

        /**
         * Método auxiliar para generar matrices con números de 6 dígitos
         * (100,000 a 999,999)
         */
        public static long[][] generarMatriz(int n) {
            long[][] matriz = new long[n][n];
            Random random = new Random();

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Genera un número aleatorio entre 100000 y 999999
                    matriz[i][j] = 100000 + random.nextInt(900000);
                }
            }
            return matriz;
        }
    }

}
