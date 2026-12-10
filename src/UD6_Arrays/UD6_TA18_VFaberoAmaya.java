/*
Programa que cree un vector de 30 enteros aleatorios entre 0 y 9, con (int) (Math.random() * 10), lo ordene y lo muestre.
20261210
Hecho por: Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Arrays;

public class UD6_TA18_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO;
        int[] vector;
        int numero, contador;

        contador = 0;
        TAMANO = 30;
        vector = new int[TAMANO];

        while (contador < vector.length) {
            numero = (int) ((Math.random() * 10));
            vector[contador] = numero;
            contador++;
        }

        Arrays.sort(vector);
        System.out.println(Arrays.toString(vector));
    }
}