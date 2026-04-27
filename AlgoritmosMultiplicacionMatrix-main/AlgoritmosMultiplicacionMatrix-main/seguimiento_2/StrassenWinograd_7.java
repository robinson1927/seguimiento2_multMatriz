package com.jhonmendez.seguimiento_2;

import java.util.Random;

public class StrassenWinograd_7 {

    /**
     * Algoritmo 7: Multiplicación de Strassen-Winograd
     */
    public static long[][] strassenWinograd(long[][] A, long[][] B, int n) {
        if (n == 1) {
            long[][] C = new long[1][1];
            C[0][0] = A[0][0] * B[0][0];
            return C;
        }

        int half = n / 2;

        // 1. Crear submatrices (Cuadrantes)
        long[][] A11 = new long[half][half];
        long[][] A12 = new long[half][half];
        long[][] A21 = new long[half][half];
        long[][] A22 = new long[half][half];
        long[][] B11 = new long[half][half];
        long[][] B12 = new long[half][half];
        long[][] B21 = new long[half][half];
        long[][] B22 = new long[half][half];

        splitMatrix(A, A11, 0, 0);
        splitMatrix(A, A12, 0, half);
        splitMatrix(A, A21, half, 0);
        splitMatrix(A, A22, half, half);
        splitMatrix(B, B11, 0, 0);
        splitMatrix(B, B12, 0, half);
        splitMatrix(B, B21, half, 0);
        splitMatrix(B, B22, half, half);

        // 2. Precomputación de Factores (Las 8 sumas/restas iniciales de Winograd)
        long[][] S1 = addMatrices(A21, A22);
        long[][] S2 = subMatrices(S1, A11);
        long[][] S3 = subMatrices(A11, A21);
        long[][] S4 = subMatrices(A12, S2);

        long[][] T1 = subMatrices(B12, B11);
        long[][] T2 = subMatrices(B22, T1);
        long[][] T3 = subMatrices(B22, B12);
        long[][] T4 = subMatrices(T2, B21);

        // 3. Las 7 Multiplicaciones Recursivas
        long[][] M1 = strassenWinograd(A11, B11, half);
        long[][] M2 = strassenWinograd(A12, B21, half);
        long[][] M3 = strassenWinograd(S4, B22, half);
        long[][] M4 = strassenWinograd(A22, T4, half);
        long[][] M5 = strassenWinograd(S1, T1, half);
        long[][] M6 = strassenWinograd(S2, T2, half);
        long[][] M7 = strassenWinograd(S3, T3, half);

        // 4. Reconstrucción con 7 sumas/restas finales
        long[][] U1 = addMatrices(M1, M6);
        long[][] U2 = addMatrices(U1, M7);
        long[][] U3 = addMatrices(U1, M3);
        long[][] U4 = addMatrices(U2, M5);

        long[][] C11 = addMatrices(M1, M2);
        long[][] C12 = addMatrices(U3, M5);
        long[][] C21 = addMatrices(U2, M4);
        // C22 es exactamente U4, no requiere operación extra
        long[][] C22 = U4;

        // 5. Unir los cuadrantes en la matriz final C
        long[][] C = new long[n][n];
        joinMatrices(C11, C, 0, 0);
        joinMatrices(C12, C, 0, half);
        joinMatrices(C21, C, half, 0);
        joinMatrices(C22, C, half, half);

        return C;
    }

    // ================= FUNCIONES AUXILIARES PARA STRASSEN Y WINOGRAD =================
    /**
     * Suma dos matrices cuadradas
     */
    public static long[][] addMatrices(long[][] A, long[][] B) {
        int n = A.length;
        long[][] C = new long[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        return C;
    }

    /**
     * Resta dos matrices cuadradas (A - B)
     */
    public static long[][] subMatrices(long[][] A, long[][] B) {
        int n = A.length;
        long[][] C = new long[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = A[i][j] - B[i][j];
            }
        }
        return C;
    }

    /**
     * Extrae un cuadrante de una matriz padre a una matriz hija
     */
    public static void splitMatrix(long[][] parent, long[][] child, int iB, int jB) {
        for (int i1 = 0, i2 = iB; i1 < child.length; i1++, i2++) {
            for (int j1 = 0, j2 = jB; j1 < child.length; j1++, j2++) {
                child[i1][j1] = parent[i2][j2];
            }
        }
    }

    /**
     * Inserta una matriz hija en el cuadrante correspondiente de una matriz
     * padre
     */
    public static void joinMatrices(long[][] child, long[][] parent, int iB, int jB) {
        for (int i1 = 0, i2 = iB; i1 < child.length; i1++, i2++) {
            for (int j1 = 0, j2 = jB; j1 < child.length; j1++, j2++) {
                parent[i2][j2] = child[i1][j1];
            }
        }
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
        long[][] resultadoNaiv = strassenWinograd(matrizA, matrizB, n);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("1. Tiempo StrassenWinograd (n): "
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
