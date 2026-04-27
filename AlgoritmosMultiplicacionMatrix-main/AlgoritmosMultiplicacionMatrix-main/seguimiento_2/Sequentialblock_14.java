package com.jhonmendez.seguimiento_2;


import java.util.Random;

public class Sequentialblock_14 {

    /**
     * Algoritmo 14: Multiplicación Secuencial por Bloques (Familia V.3) Utiliza
     * la estructura de bucles j-k-i (Pésima para lenguajes Row-Major como
     * Java).
     *
     * @param bSize Tamaño del bloque (divisor exacto de n)
     */
    public static long[][] v3SequentialBlock(long[][] A, long[][] B, int n, int bSize) {
        long[][] C = new long[n][n];

        // Bucles Externos: Navegan por los bloques en orden j-k-i
        for (int j1 = 0; j1 < n; j1 += bSize) {
            for (int k1 = 0; k1 < n; k1 += bSize) {
                for (int i1 = 0; i1 < n; i1 += bSize) {

                    // Bucles Internos: Multiplican DENTRO del bloque en orden j-k-i
                    for (int j = j1; j < j1 + bSize; j++) {
                        for (int k = k1; k < k1 + bSize; k++) {

                            // Fíjate cómo la variable 'i' (filas) es ahora la más rápida (interna)
                            for (int i = i1; i < i1 + bSize; i++) {
                                C[i][j] += A[i][k] * B[k][j];
                            }

                        }
                    }

                }
            }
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
        // PRUEBA DEL ALGORITMO 14: Sequentialblock
        // ==========================================
        // A. Tomar el tiempo de inicio
        long tiempoInicioSequentialblock = System.nanoTime();

        // B. Ejecutar el algoritmo
        long[][] resultadoSequentialblock = v3SequentialBlock(matrizA, matrizB, n, bSize);

        // C. Tomar el tiempo final
        long tiempoFinSequentialblock = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionSequentialblock = tiempoFinSequentialblock - tiempoInicioSequentialblock;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("14. Tiempo Sequential Block: "
                + tiempoEjecucionSequentialblock + " nanosegundos ("
                + (tiempoEjecucionSequentialblock / 1_000_000_000.0) + " s)");

        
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
