package com.jhonmendez.seguimiento_2;


import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ParallelBlock_9 {

    /**
     * Algoritmo 9: Multiplicación por Bloques Paralela (Parallel Block III.4)
     */
    public static long[][] parallelBlock(long[][] A, long[][] B, int n, int bSize) {
        long[][] C = new long[n][n];

        // Detectamos cuántos núcleos tiene el procesador de tu computadora
        int numThreads = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);

        // Paralelizamos el bucle externo (i1). Cada iteración se envía a un hilo.
        for (int i1 = 0; i1 < n; i1 += bSize) {

            // Creamos una variable constante para que el hilo sepa en qué fila trabaja
            final int currentI1 = i1;

            executor.submit(() -> {
                // El código interno es idéntico al Sequential Block
                for (int j1 = 0; j1 < n; j1 += bSize) {
                    for (int k1 = 0; k1 < n; k1 += bSize) {

                        for (int i = currentI1; i < currentI1 + bSize && i < n; i++) {
                            for (int j = j1; j < j1 + bSize && j < n; j++) {
                                for (int k = k1; k < k1 + bSize && k < n; k++) {
                                    C[i][j] += A[i][k] * B[k][j];
                                }
                            }
                        }

                    }
                }
            });
        }

        // Le decimos al ejecutor que no acepte más tareas y espere a que terminen todas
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
        long[][] resultadoNaiv = parallelBlock(matrizA, matrizB, n, bSize);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("1. Tiempo Parallel Block: "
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
