package com.jhonmendez.seguimiento_2;


import java.util.Random;

public class Sequentialblock_11 {

    /**
     * Algoritmo 11: Multiplicación Secuencial por Bloques (Familia IV.3)
     * Utiliza la estructura de bucles optimizada para caché: i-k-j
     *
     * @param bSize Tamaño del bloque (divisor exacto de n)
     */
    public static long[][] iv3SequentialBlock(long[][] A, long[][] B, int n, int bSize) {
        long[][] C = new long[n][n];

        // Bucles Externos: Navegan por los bloques en orden i-k-j
        for (int i1 = 0; i1 < n; i1 += bSize) {
            for (int k1 = 0; k1 < n; k1 += bSize) {
                for (int j1 = 0; j1 < n; j1 += bSize) {

                    // Bucles Internos: Multiplican DENTRO del bloque en orden i-k-j
                    for (int i = i1; i < i1 + bSize; i++) {
                        for (int k = k1; k < k1 + bSize; k++) {

                            // Fíjate cómo la variable 'j' ahora es la más rápida (interna)
                            for (int j = j1; j < j1 + bSize; j++) {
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
        // PRUEBA DEL ALGORITMO 1: NaivOnArray
        // ==========================================
        // A. Tomar el tiempo de inicio
        long tiempoInicioNaiv = System.nanoTime();

        // B. Ejecutar el algoritmo
        long[][] resultadoNaiv = iv3SequentialBlock(matrizA, matrizB, n, bSize);

        // C. Tomar el tiempo final
        long tiempoFinNaiv = System.nanoTime();

        // D. Calcular la diferencia
        long tiempoEjecucionNaiv = tiempoFinNaiv - tiempoInicioNaiv;

        // E. Imprimir el resultado (puedes pasarlo a milisegundos para que sea más legible)
        System.out.println("1. Tiempo Sequential Block: "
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
