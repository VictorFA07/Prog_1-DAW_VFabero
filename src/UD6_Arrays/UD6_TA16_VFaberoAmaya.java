/*
Escribe de nuevo el A14 usando Arrays.fill sobre tramos del vector.
20261210
Hecho por: Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Arrays;

public class UD6_TA16_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO;
        int[] vector;
        int numero, contador, contador2, limite;

        contador = 0;
        TAMANO = 10;
        numero = 1;
        vector = new int[TAMANO];

        while (contador < vector.length) {
            limite = numero;
            contador2 = 1;
            Arrays.fill(vector, numero);
            while (contador2 <= limite) {
                System.out.printf("%d", vector[contador]);
                contador2++;
            }
            numero++;
            contador++;
        }
    }
}