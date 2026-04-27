package com.jhonmendez.seguimiento_2;


import java.util.Random;

public class WinogradOriginal_4 {

    /**
     * Algoritmo 4: Multiplicación de Winograd 
     */
    public static long[][] winogradOriginal(long[][] A, long[][] B, int n) {
        long[][] C = new long[n][n];
        long[] rowFactor = new long[n];
        long[] colFactor = new long[n];

        // 1. Fase de precomputación: Factores de Fila para A
        for (int i = 0; i < n; i++) {
            rowFactor[i] = 0;
            // Solo iteramos hasta la mitad porque tomamos pares (2*j y 2*j+1)
            for (int j = 0; j < n / 2; j++) {
                rowFactor[i] += A[i][2 * j] * A[i][2 * j + 1];
            }
        }

        // 2. Fase de Precomputación: Factores de Columna para B
        for (int i = 0; i < n; i++) {
            colFactor[i] = 0;
            for (int j = 0; j < n / 2; j++) {
                colFactor[i] += B[2 * j][i] * B[2 * j + 1][i];
            }
        }

        // 3. Fase Principal: Cálculo de la Matriz C
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Inicializamos restando los factores precalculados
                C[i][j] = -rowFactor[i] - colFactor[j];

                // El bucle interno solo va hasta n/2
                for (int k = 0; k < n / 2; k++) {
                    // SOLO HAY UNA multiplicación (*) en el centro
                    C[i][j] += (A[i][2 * k] + B[2 * k + 1][j]) * (A[i][2 * k + 1] + B[2 * k][j]);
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
        long[][] resultadoNaiv = winogradOriginal(matrizA, matrizB, n);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("14. Tiempo WinogradOriginal: "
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
