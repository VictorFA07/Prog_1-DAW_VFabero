/*
Programa que pide veinte números enteros, los guarda en un vector y muestra por separado la suma de los positivos y la de los negativos.
20261127
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA04_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO;
        int [] vector;
        int sumaPositivos, sumaNegativos, i;
        Scanner sc = new Scanner(System.in);

        TAMANO = 20;
        i = 0;
        sumaNegativos = 0;
        sumaPositivos = 0;
        vector = new int[TAMANO];

        System.out.printf("Introduce %d valores:%n", TAMANO);

        while (i < vector.length) {
            vector[i] = sc.nextInt();
            if (vector[i] > 0) {
                sumaPositivos += vector[i];
            } else if (vector[i] < 0) {
                sumaNegativos += vector[i];
            }
            i++;
        }

        System.out.printf("%nEl vector es: ");

        for (int valor:vector) {
            System.out.print(" " + valor);
        }

        System.out.printf("%nLa suma de los positivos vale %d, y la de los negativos %d.", sumaPositivos, sumaNegativos);
    }
}