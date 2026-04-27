package com.jhonmendez.seguimiento_2;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.Random;

public class ParallelBlock_12 {

    /**
     * Algoritmo 12: Multiplicación por Bloques Paralela (Familia IV.4) Combina
     * hilos múltiples con el orden de bucles amigable con la caché (i-k-j).
     */
    public static long[][] iv4ParallelBlock(long[][] A, long[][] B, int n, int bSize) {
        long[][] C = new long[n][n];

        int numThreads = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);

        // Paralelizamos el bucle externo de filas de bloques (i1)
        for (int i1 = 0; i1 < n; i1 += bSize) {

            final int currentI1 = i1; // Variable "congelada" para el hilo

            executor.submit(() -> {
                // El orden a partir de aquí es estricto: k1, luego j1
                for (int k1 = 0; k1 < n; k1 += bSize) {
                    for (int j1 = 0; j1 < n; j1 += bSize) {

                        // Bucles internos en orden i-k-j
                        for (int i = currentI1; i < currentI1 + bSize && i < n; i++) {
                            for (int k = k1; k < k1 + bSize && k < n; k++) {

                                // Bucle interno 'j': Avance lineal ultra rápido en memoria
                                for (int j = j1; j < j1 + bSize && j < n; j++) {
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
        long[][] resultadoNaiv = iv4ParallelBlock(matrizA, matrizB, n, bSize);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("1. Tiempo Parrarel Block: "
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
