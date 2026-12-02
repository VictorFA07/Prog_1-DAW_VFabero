/*
Programa que guarde en un vector una secuencia aritmética y la muestre. Una secuencia aritmética empieza en un valor inicial V y avanza con incrementos de 1.
20261202
Hecho por: Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA13_VFaberoAmaya {
    public static void main(String[] args) {

        int[] vector;
        int v, i, n, contador1, contador2;
        Scanner sc = new Scanner(System.in);

        contador1 = 0;

        System.out.println("El programa va a calcular una secuencia que parta desde el número 'v', con paso 'i' un total de 'n' veces; tú decides los valores de v, i y n.");
        System.out.print("Asígnale un valor a 'v': ");
        v = sc.nextInt();
        System.out.print("Asígnale un valor a 'i': ");
        i = sc.nextInt();
        System.out.print("Asígnale un valor a 'n', debe ser positivo: ");
        n = sc.nextInt();

        vector = new int[n];

        while (contador1 < vector.length) {
            vector[contador1] = v;
            System.out.printf("%d, ", vector[contador1]);
            v += i;
            contador1++;
        }
    }
}