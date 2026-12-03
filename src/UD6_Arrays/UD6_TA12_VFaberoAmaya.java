/*
Programa que cree un vector de 10 enteros y muestre un menú.
20261130
Hecho por Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Scanner;

public class UD6_TA12_VFaberoAmaya {
    public static void main(String[] args) {

        boolean mostrar, introducir, salir, error;
        final int TAMANO;
        int [] vector;
        int i, posicion;
        char respuesta;
        Scanner sc = new Scanner(System.in);

        i = 0;
        TAMANO = 10;
        vector = new int[TAMANO];
        mostrar = false;
        introducir = false;
        salir = false;
        error = false;

        while (i < vector.length) {
            vector[i] = 0;
            i++;
        }

        do {
            System.out.printf("a. Mostrar valores%nb. Introducir valor%nc. Salir%n");
            respuesta = sc.nextLine().toUpperCase().charAt(0);
            switch (respuesta) {
                case 'A' -> mostrar = true;
                case 'B' -> introducir = true;
                case 'C' -> salir = true;
                default -> error = true;
            }

            if (mostrar) {
                i = 0;
                while (i < vector.length) {
                    System.out.print(" " + vector[i]);
                    i++;
                }
                mostrar = false;
            }

            if (introducir) {
                System.out.printf("%n¿En qué posición desea introducir el número? Hay %d posiciones: ", TAMANO);
                posicion = sc.nextInt();
                System.out.printf("¿Qué número desea introducir en la posición %d? Actual: %d. ", posicion, vector[posicion]);
                vector[posicion] = sc.nextInt();
                introducir = false;
                sc.nextLine();
            }

            if (error) {
                System.out.println("Error, respuesta no válida.");
                error = false;
            }

            System.out.println();
        } while (!salir);

        System.out.println("Programa cerrado.");
    }
}