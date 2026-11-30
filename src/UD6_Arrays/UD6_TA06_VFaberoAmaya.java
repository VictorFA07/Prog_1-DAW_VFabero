/*
Programa que pide dos enteros, N y M, crea un vector de tamaño N, escriba M en todas sus posiciones y lo muestra.
20261130
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA06_VFaberoAmaya {
    public static void main(String[] args) {

        int n, m, i;
        int[] vector;
        Scanner sc = new Scanner(System.in);

        i = 0;

        System.out.print("Por favor introduzca el tamaño que desea que tenga el vector: ");
        n = sc.nextInt();
        System.out.print("\nIntroduzca ahora el número que desea que muestre: ");
        m = sc.nextInt();

        vector = new int[n];
        System.out.println();

        while (i < vector.length) {
            vector[i] = m;
            System.out.print(" " + vector[i]);
            i++;
        }
    }
}