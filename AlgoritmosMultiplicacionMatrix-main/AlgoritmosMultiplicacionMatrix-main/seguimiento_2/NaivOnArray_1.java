package com.jhonmendez.seguimiento_2;

import java.util.Random;

public class NaivOnArray_1 {

    /**
     * Algoritmo 1: Multiplicación clásica de matrices (NaivOnArray)
     *
     * @param A Matriz de tamaño n x n
     * @param B Matriz de tamaño n x n
     * @param n Dimensión de las matrices (debe ser potencia de 2)
     * @return Matriz C resultante de la multiplicación
     */
    public static long[][] naivOnArray(long[][] A, long[][] B, int n) {
        // Inicializamos la matriz resultado con ceros por defecto en Java
        long[][] C = new long[n][n];

        // Bucle i: Recorre las filas de la matriz A
        for (int i = 0; i < n; i++) {
            // Bucle j: Recorre las columnas de la matriz B
            for (int j = 0; j < n; j++) {
                // C[i][j] ya es 0, pero por formalidad algorítmica:
                C[i][j] = 0;

                // Bucle k: Realiza el producto punto entre la fila i de A y columna j de B
                for (int k = 0; k < n; k++) {
                    C[i][j] += A[i][k] * B[k][j];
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

        System.out.println("1. Tiempo NaivOnArray: "
                + tiempoEjecucionNaiv + " ns ("
                + (tiempoEjecucionNaiv / 1_000_000_000.0) + " s)");
        // Aquí abajo harás lo mismo para el algoritmo 2, 3, etc...
    }

    public static long[][] generarMatriz(int n) {
        long[][] matriz = new long[n][n];

        // SEMILLA FIJA → siempre genera la misma matriz
        Random random = new Random(12345);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = 100000 + random.nextInt(900000);
            }
        }

        return matriz;
    }
}