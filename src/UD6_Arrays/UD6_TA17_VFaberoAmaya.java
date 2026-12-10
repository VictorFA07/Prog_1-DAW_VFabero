/*
Programa que pida 20 enteros, guarde los 10 primeros en un vector y los 10 últimos en otro, y diga si los dos vectores son iguales.
20261210
Hecho por: Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class UD6_TA17_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO;
        int[] vector1, vector2;
        int contador1, contador2, numero;
        String enunciadoSi, enunciadoNo;
        Scanner sc = new Scanner(System.in);

        enunciadoSi = "Los dos vectores son iguales.";
        enunciadoNo = "Los vectores son diferentes.";
        TAMANO = 10;
        vector1 = new int[TAMANO];
        vector2 = new int[TAMANO];
        contador1 = 0;
        contador2 = 0;

        while (contador1 < vector1.length) {
            System.out.print("\nIntroduzca un número para el primer vector: ");
            numero = sc.nextInt();
            vector1[contador1] = numero;
            contador1++;
        }

        while (contador2 < vector1.length) {
            System.out.print("\nIntroduzca un número para el segundo vector: ");
            numero = sc.nextInt();
            vector2[contador2] = numero;
            contador2++;
        }

        System.out.printf((Arrays.equals(vector1, vector2)) ? enunciadoSi : enunciadoNo);
    }
}