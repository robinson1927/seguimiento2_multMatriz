package com.jhonmendez.seguimiento_2;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ParallelBlock_15 {

    /**
     * Algoritmo 15: Multiplicación por Bloques Paralela (Familia V.4) Combina
     * hilos múltiples con el orden j-k-i (Provoca ineficiencia de caché y False
     * Sharing).
     */
    public static long[][] v4ParallelBlock(long[][] A, long[][] B, int n, int bSize) {
        long[][] C = new long[n][n];

        int numThreads = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);

        // Paralelizamos el bucle externo 'j1' (Asignamos columnas de bloques a cada hilo)
        for (int j1 = 0; j1 < n; j1 += bSize) {

            final int currentJ1 = j1; // Variable congelada para el hilo

            executor.submit(() -> {
                // El orden a partir de aquí es estricto: k1, luego i1
                for (int k1 = 0; k1 < n; k1 += bSize) {
                    for (int i1 = 0; i1 < n; i1 += bSize) {

                        // Bucles internos en orden j-k-i
                        for (int j = currentJ1; j < currentJ1 + bSize && j < n; j++) {
                            for (int k = k1; k < k1 + bSize && k < n; k++) {

                                // Bucle interno 'i': Avance vertical (el anti-patrón de Row-Major)
                                for (int i = i1; i < i1 + bSize && i < n; i++) {
                                    C[i][j] += A[i][k] * B[k][j];
                                }

                            }
                        }

                    }
                }
            });
        }

        executor.shutdown();
        try {
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return C;
    }

    public static void main(String[] args) {
        // 1. Definir el tamaño n (debe ser potencia de 2, por ejemplo: 2, 4, 8, 16, 64, 128)
        // Para pruebas iniciales usa 64. Para casos fuertes usa 256 o 512.
        int n = 2048;
        int bSize = 16;

        System.out.println("--- Iniciando Pruebas de Multiplicación de Matrices ---");
        System.out.println("Tamaño de la matriz (n): " + n + "x" + n);

        // 2. Generar las dos matrices con números de 6 dígitos
        long[][] matrizA = generarMatriz(n);
        long[][] matrizB = generarMatriz(n);

        // ==========================================
        // PRUEBA DEL ALGORITMO 15: ParallelBlock
        // ==========================================
        // A. Tomar el tiempo de inicio
        long tiempoInicioParallel = System.nanoTime();

        // B. Ejecutar el algoritmo
        long[][] resultadoParallel = v4ParallelBlock(matrizA, matrizB, n, bSize);

        // C. Tomar el tiempo final
        long tiempoFinParallel = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionParallel = tiempoFinParallel - tiempoInicioParallel;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("15. Tiempo Parallel Block: "
                + tiempoEjecucionParallel + " nanosegundos ("
                + (tiempoEjecucionParallel / 1_000_000_000.0) + " s)");

    }

    public static long[][] generarMatriz(int n) {
        long[][] matriz = new long[n][n];
        Random random = new Random(12345);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Genera un número aleatorio entre 100000 y 999999
                matriz[i][j] = 100000 + random.nextInt(900000);
            }
        }
        return matriz;
    }

}
