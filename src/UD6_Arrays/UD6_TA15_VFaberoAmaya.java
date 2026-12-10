/*
Escribe de nuevo el A6 usando Arrays.fill para llenar el vector y Arrays.toString para mostrarlo.
20261210
Hecho por: Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class UD6_TA15_VFaberoAmaya {
    public static void main(String[] args) {
        int contador, n, m;
        int [] vector;
        Scanner sc = new Scanner(System.in);

        contador = 0;

        System.out.print("Por favor introduzca el tamaño que desea que tenga el vector: ");
        n = sc.nextInt();
        System.out.print("\nIntroduzca ahora el número que desea que muestre: ");
        m = sc.nextInt();

        vector = new int[n];
        System.out.println();

        while (contador < vector.length) {
            Arrays.fill(vector, m);
            contador++;
        }

        System.out.println(Arrays.toString(vector));
    }
}