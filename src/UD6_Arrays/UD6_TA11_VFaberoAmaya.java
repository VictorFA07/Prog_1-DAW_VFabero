/*
Programa que cree dos vectores de 100 enteros, llene el primero con los valores del 1 al 100, copie todos los valores del primero en el segundo en orden inverso y muestre los dos.
20261130
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

public class UD6_TA11_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO;
        int[] vector1, vector2;
        int i, j;

        i = 0;
        j = 0;
        TAMANO = 100;
        vector1 = new int[TAMANO];
        vector2 = new int[TAMANO];

        System.out.println("El vector 1 es:");
        while (i < vector1.length) {
            vector1[i] = i + 1;
            System.out.print(" " + vector1[i]);
            i++;
        }
        i = 100;

        System.out.println("\nEl vector 2 es:");
        while (i > 0) {
            vector2[j] = i;
            System.out.print(" " + vector2[j]);
            i--;
            j++;
        }
    }
}