package com.jhonmendez.seguimiento_2;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.Random;

public class EnhancedParallelBlock_13 {

    /**
     * Algoritmo 13: Multiplicación por Bloques Paralela Mejorada (Familia IV.5)
     * Combina i-k-j (Caché), Multithreading (Chunks) y Loop Unrolling en la
     * dimensión 'j'.
     */
    public static long[][] iv5EnhancedParallelBlock(long[][] A, long[][] B, int n, int bSize) {
        long[][] C = new long[n][n];
        int numThreads = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);

        // Asignamos paquetes de filas enteros (chunks) a cada hilo
        int chunkSize = n / numThreads;
        if (chunkSize == 0) {
            chunkSize = bSize;
        }

        for (int i1 = 0; i1 < n; i1 += chunkSize) {
            final int startI1 = i1;
            final int endI1 = Math.min(i1 + chunkSize, n);

            executor.submit(() -> {
                for (int iBlock = startI1; iBlock < endI1; iBlock += bSize) {
                    // Orden IV estricto para bloques: k1, luego j1
                    for (int k1 = 0; k1 < n; k1 += bSize) {
                        for (int j1 = 0; j1 < n; j1 += bSize) {

                            // Bucles internos en orden i-k-j
                            for (int i = iBlock; i < iBlock + bSize && i < n; i++) {
                                for (int k = k1; k < k1 + bSize && k < n; k++) {

                                    // EL ENHANCEMENT: Loop Unrolling factor 4 sobre 'j' (avanza horizontalmente)
                                    for (int j = j1; j < j1 + bSize && j < n; j += 4) {

                                        if (j + 3 < n) {
                                            // Procesamos 4 columnas consecutivas de C y B de un solo golpe
                                            C[i][j] += A[i][k] * B[k][j];
                                            C[i][j + 1] += A[i][k] * B[k][j + 1];
                                            C[i][j + 2] += A[i][k] * B[k][j + 2];
                                            C[i][j + 3] += A[i][k] * B[k][j + 3];
                                        } else {
                                            // Manejo del residuo si el bloque corta antes de 4
                                            for (int remJ = j; remJ < j1 + bSize && remJ < n; remJ++) {
                                                C[i][remJ] += A[i][k] * B[k][remJ];
                                            }
                                            break;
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
        long[][] resultadoNaiv = iv5EnhancedParallelBlock(matrizA, matrizB, n, bSize);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("13. Tiempo EnhacedParrarelBlock: "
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
