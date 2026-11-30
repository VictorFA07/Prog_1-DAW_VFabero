/*
Programa que pide dos enteros, P y Q, crea un vector que contiene todos los valores desde P hasta Q, ambos incluidos, y lo muestra.
20261130
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA07_VFaberoAmaya {
    public static void main(String[] args) {

        int p, q, i, j, tamano;
        int[] vector;
        Scanner sc = new Scanner(System.in);

        i = 0;

        System.out.print("Introduzca cual desea que sea el límite menor del vector: ");
        p = sc.nextInt();
        System.out.print("\nIntroduzca ahora el límite mayor: ");
        q = sc.nextInt();

        if (p < q) {
            tamano = (q - p) + 1;
            j = p;
        } else {
            tamano = (p - q) + 1;
            j = q;
        }

        vector = new int[tamano];
        System.out.println();

        while (i < vector.length) {
            vector[i] = j;
            System.out.print(" " + vector[i]);
            i++;
            j++;
        }
    }
}