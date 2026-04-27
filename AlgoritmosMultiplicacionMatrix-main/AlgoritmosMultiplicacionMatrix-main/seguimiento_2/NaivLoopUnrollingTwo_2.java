package com.jhonmendez.seguimiento_2;

import java.util.Random;

public class NaivLoopUnrollingTwo_2 {

    /**
     * Algoritmo 2: Multiplicación con Loop Unrolling factor 2
     */
    public static long[][] naivLoopUnrollingTwo(long[][] A, long[][] B, int n) {
        long[][] C = new long[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = 0;
                // k avanza de 2 en 2
                for (int k = 0; k < n; k += 2) {
                    // Hacemos el trabajo de la iteración 'k' y 'k+1' al mismo tiempo
                    C[i][j] += A[i][k] * B[k][j] + A[i][k + 1] * B[k + 1][j];
                }
            }
        }
        return C;
    }

    public static void main(String[] args) {
        // 1. Definir el tamaño n (debe ser potencia de 2, por ejemplo: 2, 4, 8, 16, 64, 128)
        // Para pruebas iniciales usa 64. Para casos fuertes usa 256 o 512.
        int n = 2048;

        System.out.println("--- Iniciando Pruebas de Multiplicación de Matrices ---");
        System.out.println("Tamaño de la matriz (n): " + n + "x" + n);

        // 2. Generar las dos matrices con números de 6 dígitos
        long[][] matrizA = generarMatriz(n);
        long[][] matrizB = generarMatriz(n);

        // ==========================================
        // PRUEBA DEL ALGORITMO 2: NaivLoop
        // ==========================================
        // A. Tomar el tiempo de inicio
        long tiempoInicioNaiv = System.nanoTime();

        // B. Ejecutar el algoritmo
        long[][] resultadoNaiv = naivLoopUnrollingTwo(matrizA, matrizB, n);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("2. Tiempo NaivLoopUnrollingTwo: "
                + tiempoEjecucionNaiv + " ns ("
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
