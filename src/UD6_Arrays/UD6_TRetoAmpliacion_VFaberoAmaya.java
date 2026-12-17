/*
La criba de Eratóstenes es un algoritmo que permite hallar muchos números primos menores que un número natural dado. Se forma una tabla con todos los números naturales
comprendidos entre 2 y n, y se van tachando los números que no son primos de la siguiente manera: Comenzando por el 2, se tachan todos sus múltiplos; comenzando de nuevo,
cuando se encuentra un número entero que no ha sido tachado, ese número es declarado primo, y se procede a tachar todos sus múltiplos, así sucesivamente. El proceso termina
cuando el cuadrado del siguiente número confirmado como primo es mayor que n.
20261214
Hecho por: Víctor Fabero Amaya.
 */

package UD6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class UD6_TRetoAmpliacion_VFaberoAmaya {
    public static void main(String[] args) {
        boolean cuadradoEsMayor, numeroLimiteValido;
        final int VALOR_NULO;
        int numeroLimite, contador, contadorArray, primo, contadorPrimo, multiplo;
        int[] numerosNaturales, solucion;
        Scanner sc = new Scanner(System.in);

        contadorArray = 1;
        contador = -1;
        cuadradoEsMayor = false;
        numeroLimiteValido = false;
        primo = 0;
        VALOR_NULO = -1;

        System.out.print("Introduzca un número y le diré los números primos que hay desde el 0 hasta ese número: ");
        do {
            numeroLimite = sc.nextInt();
            if (numeroLimite < 2) {
                System.out.print("El número debe de ser mayor o igual a 2, sino no habrá ningún número primo: ");
            } else {
                numeroLimiteValido = true;
            }
        } while (!numeroLimiteValido);

        numerosNaturales = new int[numeroLimite];

        while (!cuadradoEsMayor) {
            primo++;
            contador++;
            contadorPrimo = 2;

            if (numerosNaturales[contador] == VALOR_NULO) {
                continue;
            }

            if (primo == 1) {
                numerosNaturales[contador] = VALOR_NULO;
                continue;
            }

            numerosNaturales[contador] = primo;

            do {
                multiplo = primo * contadorPrimo;
                if (multiplo > numeroLimite) {
                    break;
                }
                numerosNaturales[multiplo - 1] = VALOR_NULO;
                contadorPrimo++;
            } while (1 == 1);

            if ((primo * primo) > numeroLimite) {
                cuadradoEsMayor = true;
            }
        }

        contador = 0;

        while (contador < numerosNaturales.length) {
            if (numerosNaturales[contador] == 0) {
                numerosNaturales[contador] = contadorArray;
            }
            contador++;
            contadorArray++;
        }

        System.out.printf("Los números primos comprendidos entre el 2 y el %d son: ", numeroLimite);

        contadorArray = 0;
        contador = 0;

        while (contadorArray < numerosNaturales.length) {
            if (numerosNaturales[contadorArray] != VALOR_NULO) {
                contador++;
            }
            contadorArray++;
        }

        solucion = new int[contador];
        contadorArray = 0;
        contador = 0;

        while (contador < numerosNaturales.length) {
            if (numerosNaturales[contador] != VALOR_NULO) {
                solucion[contadorArray] = numerosNaturales[contador];
                contadorArray++;
            }
            contador++;
        }

        System.out.println(Arrays.toString(solucion));
    }
}