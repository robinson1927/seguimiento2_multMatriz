package com.jhonmendez.seguimiento_2;

import java.util.Random;

public class WinogradScaled_5 {

    /**
     * Algoritmo 5: Multiplicación de Winograd con escalado (Winograd Scaled)
     */
    public static long[][] winogradScaled(long[][] A, long[][] B, int n) {
        long[][] C = new long[n][n];

        // 1. Calcular el valor máximo absoluto de A y B
        long maxA = 0;
        long maxB = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (Math.abs(A[i][j]) > maxA) {
                    maxA = Math.abs(A[i][j]);
                }
                if (Math.abs(B[i][j]) > maxB) {
                    maxB = Math.abs(B[i][j]);
                }
            }
        }

        // 2. Calcular el factor de escala lambda
        // Si A está vacía (0), lambda es 1 para evitar división por cero
        double lambda = (maxA == 0) ? 1.0 : Math.sqrt((double) maxB / (double) maxA);

        // 3. Crear matrices escaladas temporalmente usando punto flotante
        double[][] scaledA = new double[n][n];
        double[][] scaledB = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                scaledA[i][j] = A[i][j] * lambda;
                scaledB[i][j] = B[i][j] / lambda;
            }
        }

        // 4. Lógica de Winograd Original sobre las matrices escaladas
        double[] rowFactor = new double[n];
        double[] colFactor = new double[n];

        for (int i = 0; i < n; i++) {
            rowFactor[i] = 0;
            for (int j = 0; j < n / 2; j++) {
                rowFactor[i] += scaledA[i][2 * j] * scaledA[i][2 * j + 1];
            }
        }

        for (int i = 0; i < n; i++) {
            colFactor[i] = 0;
            for (int j = 0; j < n / 2; j++) {
                colFactor[i] += scaledB[2 * j][i] * scaledB[2 * j + 1][i];
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double tempC = -rowFactor[i] - colFactor[j];
                for (int k = 0; k < n / 2; k++) {
                    tempC += (scaledA[i][2 * k] + scaledB[2 * k + 1][j]) * (scaledA[i][2 * k + 1] + scaledB[2 * k][j]);
                }
                // Retornamos el valor exacto a long
                C[i][j] = Math.round(tempC);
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
        // PRUEBA DEL ALGORITMO 1: NaivOnArray
        // ==========================================
        // A. Tomar el tiempo de inicio
        long tiempoInicioNaiv = System.nanoTime();

        // B. Ejecutar el algoritmo
        long[][] resultadoNaiv = winogradScaled(matrizA, matrizB, n);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("1. Tiempo Winograd Scaled: "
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
