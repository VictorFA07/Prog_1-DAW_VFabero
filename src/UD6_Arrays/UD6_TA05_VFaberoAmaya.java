/*
Programa que pide veinte números reales y calcula su media.
20261130
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA05_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO;
        double[] vector;
        double suma, media;
        int i;
        Scanner sc = new Scanner(System.in);

        TAMANO = 20;
        i = 0;
        suma = 0;
        vector = new double[TAMANO];

        System.out.printf("Introduce %d valores:%n", TAMANO);

        while (i < vector.length) {
            vector[i] = sc.nextInt();
            suma += vector[i];
            i++;
        }

        media = suma / TAMANO;

        System.out.printf("%nLa media de los 20 números es: %.2f.", media);
    }
}