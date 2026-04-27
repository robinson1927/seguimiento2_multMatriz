package com.jhonmendez.seguimiento_2;


import java.util.Random;

public class StrassenNaiv_6 {

    /**
     * Algoritmo 6: Multiplicación de Strassen (Versión Naiv)
     */
    public static long[][] strassenNaiv(long[][] A, long[][] B, int n) {
        // Caso base de la recursión: Cuando la matriz es de 1x1
        if (n == 1) {
            long[][] C = new long[1][1];
            C[0][0] = A[0][0] * B[0][0];
            return C;
        }

        int half = n / 2;

        // 1. Crear submatrices (Dividir A y B en 4 cuadrantes)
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

        // 2. Calcular los 7 productos de Strassen (M1 a M7) mediante llamadas recursivas
        long[][] M1 = strassenNaiv(addMatrices(A11, A22), addMatrices(B11, B22), half);
        long[][] M2 = strassenNaiv(addMatrices(A21, A22), B11, half);
        long[][] M3 = strassenNaiv(A11, subMatrices(B12, B22), half);
        long[][] M4 = strassenNaiv(A22, subMatrices(B21, B11), half);
        long[][] M5 = strassenNaiv(addMatrices(A11, A12), B22, half);
        long[][] M6 = strassenNaiv(subMatrices(A21, A11), addMatrices(B11, B12), half);
        long[][] M7 = strassenNaiv(subMatrices(A12, A22), addMatrices(B21, B22), half);

        // 3. Reconstruir los 4 cuadrantes de la matriz C
        long[][] C11 = addMatrices(subMatrices(addMatrices(M1, M4), M5), M7);
        long[][] C12 = addMatrices(M3, M5);
        long[][] C21 = addMatrices(M2, M4);
        long[][] C22 = addMatrices(subMatrices(addMatrices(M1, M3), M2), M6);

        // 4. Unir los cuadrantes en la matriz final C
        long[][] C = new long[n][n];
        joinMatrices(C11, C, 0, 0);
        joinMatrices(C12, C, 0, half);
        joinMatrices(C21, C, half, 0);
        joinMatrices(C22, C, half, half);

        return C;
    }

// ================= FUNCIONES AUXILIARES PARA STRASSEN =================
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

    public static void splitMatrix(long[][] parent, long[][] child, int iB, int jB) {
        for (int i1 = 0, i2 = iB; i1 < child.length; i1++, i2++) {
            for (int j1 = 0, j2 = jB; j1 < child.length; j1++, j2++) {
                child[i1][j1] = parent[i2][j2];
            }
        }
    }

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
        long[][] resultadoNaiv = strassenNaiv(matrizA, matrizB, n);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("1. Tiempo Strassen Naiv: "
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
