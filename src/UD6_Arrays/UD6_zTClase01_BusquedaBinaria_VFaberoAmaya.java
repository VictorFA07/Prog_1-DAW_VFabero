package UD6_Arrays;

import java.util.Scanner;

public class UD6_zTClase01_BusquedaBinaria_VFaberoAmaya {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int contadorPosiciones = 0, i = 0, j;
        int[] elementos = {
                123,
                156,
                986,
                124,
                131,
                123,
                129,
                123,
        };

        System.out.print("Qué número quires buscar? ");
        int buscado = sc.nextInt();

        System.out.printf("El número está en las posiciones");

        while (i < elementos.length) {
            if (elementos[i] == buscado) {
                contadorPosiciones++;
            }
            i++;
        }

        if (contadorPosiciones == 0) {
            System.out.println("\nOh, vaya, el número no se encuentra en ninguna posición del array.");
            System.exit(0);
        }

        j = elementos.length - 1;

        while (j >= 0) {
            if (elementos[j] == buscado) {
                if (contadorPosiciones == 1) {
                    System.out.printf(" y %d.", j);
                    break;
                }
                System.out.printf(", %d", j);
                contadorPosiciones--;
            }
            j--;
        }
    }
}