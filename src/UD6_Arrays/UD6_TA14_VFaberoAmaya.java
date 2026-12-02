/*
Programa que cree un vector de enteros con una secuencia de un número repetido su mismo número de veces hasta el 10.
20261202
Hecho por: Víctor Fabero Amaya
 */

package UD6_Arrays;

public class UD6_TA14_VFaberoAmaya {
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
            vector[contador] = numero;
            while (contador2 <= limite) {
                System.out.printf("%d", vector[contador]);
                contador2++;
            }
            numero++;
            contador++;
        }
    }
}