/*
Programa que crea un vector con 100 números reales aleatorios entre 0,0 y 1,0, usando Math.random(), pide al usuario un real R y muestre cuántos valores del vector son iguales o mayores que R.
20261130
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA08_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO;
        int i, contadorIgual, contadorMayor;
        double r;
        double[] vector;
        Scanner sc = new Scanner(System.in);

        TAMANO = 100;
        i = 0;
        contadorIgual = 0;
        contadorMayor = 0;
        vector = new double[TAMANO];

        System.out.print("Introduzca un número entre 0,0 y 1,0 le diré cuantos números del vector (de 100 números) son mayores o iguales: ");
        r = sc.nextDouble();

        while (i < vector.length) {
            vector[i] = Math.random();
            if (r == vector[i]) {
                contadorIgual++;
            } else if (r < vector[i]) {
                contadorMayor++;
            }
            i++;
        }

        System.out.printf("%nHay %d valores iguales en el vector, y, %d valores del vector son mayores que el número que has introducido.", contadorIgual, contadorMayor);
    }
}