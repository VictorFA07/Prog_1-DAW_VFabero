/*
Programa que cree un vector de 100 enteros y lo llene con valores aleatorios entre 1 y 10, con (int) (1 + Math.random() * 10). Después pedirá un valor N y mostrará en qué posiciones del vector aparece.
20261130
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA09_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO;
        int[] vector;
        int i, n;
        Scanner sc = new Scanner(System.in);

        TAMANO = 100;
        vector = new int[TAMANO];
        i = 0;

        System.out.print("Introduce un valor entre 1 y 10, mostraré en que posiciones del vector de 100 números está: ");
        n = sc.nextInt();

        while (i < vector.length) {
            vector[i] = (int) (1 + Math.random() * 10);
            if (vector[i] == n) {
                System.out.printf("%nEl %d está en la posición %d.", n, i);
            }
            i++;
        }
    }
}