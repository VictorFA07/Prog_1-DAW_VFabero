/*
Programa para hacer cálculos con las alturas, en metros, de un grupo de personas. Pedirá un valor N y guardará en un vector N alturas tecleadas por el usuario.
Después mostrará la altura media, la máxima y la mínima, y cuántas personas miden por encima y por debajo de la media.
20261130
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA10_VFaberoAmaya {
    public static void main(String[] args) {

        int n, i, contadorEncima, contadorDebajo;
        double min, max, media, suma, altura;
        double[] vector;
        Scanner sc = new Scanner(System.in);

        i = 1;
        contadorDebajo = 0;
        contadorEncima = 0;

        System.out.print("Dime cuántas alturas (en metros) vas a introducir: ");
        n = sc.nextInt();

        vector = new double[n];

        System.out.print("\nIntroduzca la primera altura: ");
        altura = sc.nextDouble();
        vector[0] = altura;
        suma = altura;
        min = altura;
        max = altura;

        while (i < vector.length) {
            System.out.print("\nIntroduzca la siguiente: ");
            altura = sc.nextDouble();
            vector[i] = altura;
            suma += vector[i];
            min = Math.min(min, altura);
            max = Math.max(max, altura);
            i++;
        }
        i = 0;

        media = suma / n;

        while (i < vector.length) {
            if (vector[i] > media) {
                contadorEncima++;
            } else if (vector[i] < media) {
                contadorDebajo++;
            }
            i++;
        }

        System.out.printf("%nLa altura media es %.2f m, la máxima es %.2f m, y la mínima, %.2f m. Hay %d personas por encima de la media y %d por debajo.", media, max, min, contadorEncima, contadorDebajo);
    }
}