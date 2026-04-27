package com.jhonmendez.seguimiento_2;


import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class EnhancedParallelBlock_10 {

    /**
     * Algoritmo 10: Multiplicación por Bloques Paralela Mejorada (Enhanced
     * Parallel Block III.5) Combina Tiling (Caché), Multithreading (Núcleos) y
     * Loop Unrolling (Pipeline de CPU).
     */
    public static long[][] enhancedParallelBlock(long[][] A, long[][] B, int n, int bSize) {
        long[][] C = new long[n][n];
        int numThreads = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);

        // En lugar de una tarea por bloque, calculamos un "chunk" (porción) para cada hilo
        int chunkSize = n / numThreads;
        // Si la matriz es más pequeña que el número de hilos, asignamos al menos 1 fila
        if (chunkSize == 0) {
            chunkSize = bSize;
        }

        for (int i1 = 0; i1 < n; i1 += chunkSize) {
            final int startI1 = i1;
            final int endI1 = Math.min(i1 + chunkSize, n);

            executor.submit(() -> {
                // Cada hilo procesa un súper-bloque (varias filas de bloques a la vez)
                for (int iBlock = startI1; iBlock < endI1; iBlock += bSize) {
                    for (int j1 = 0; j1 < n; j1 += bSize) {
                        for (int k1 = 0; k1 < n; k1 += bSize) {

                            // Bucle interno operando sobre los bloques en Caché
                            for (int i = iBlock; i < iBlock + bSize && i < n; i++) {
                                for (int j = j1; j < j1 + bSize && j < n; j++) {

                                    // EL ENHANCEMENT: Loop Unrolling factor 4 dentro del bloque
                                    for (int k = k1; k < k1 + bSize && k < n; k += 4) {
                                        // Verificamos que no nos salgamos de los límites
                                        if (k + 3 < n) {
                                            C[i][j] += A[i][k] * B[k][j]
                                                    + A[i][k + 1] * B[k + 1][j]
                                                    + A[i][k + 2] * B[k + 2][j]
                                                    + A[i][k + 3] * B[k + 3][j];
                                        } else {
                                            // Residuo si el bloque corta antes de 4
                                            for (int remK = k; remK < k1 + bSize && remK < n; remK++) {
                                                C[i][j] += A[i][remK] * B[remK][j];
                                            }
                                            break; // Termina este bloque k
                                        }
                                    }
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
        int bSize=16;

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
        long[][] resultadoNaiv = enhancedParallelBlock(matrizA, matrizB, n, bSize);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("1. Tiempo EnhancedParallelBlock: "
                + tiempoEjecucionNaiv + " nanosegundos ("
                + (tiempoEjecucionNaiv / 1_000_000_000.0) + " s)");

        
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
