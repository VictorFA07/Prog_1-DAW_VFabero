/*
Programa que muestre el ranking de un torneo de ajedrez con 8 jugadores. Pedirá la puntuación de cada jugador —valores enteros, habitualmente entre 1000 y 2800— y mostrará las puntuaciones ordenadas de mayor a menor.
20261210
Hecho por: Víctor Fabero Amaya
 */

package UD6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class UD6_TA19_VFaberoAmaya {
    public static void main(String[] args) {

        int[] puntuaciones;
        int puntuacion, i, pasada, auxiliar;
        Scanner sc = new Scanner(System.in);

        pasada = 1;
        i = 0;
        String[] jugadores = {
                "Magnus Carlsen",
                "Gotham Chess",
                "Fabiano Caruana",
                "Hikaru Nakamura",
                "Jaime Capote",
                "Javokhir Sindarov",
                "Wesley So",
                "Johan Liebert",
        };
        puntuaciones = new int[jugadores.length];

        while (i < jugadores.length) {
            System.out.printf("¿Cuántos puntos tiene %s en el ranking (va de 1000 a 2800)? ", jugadores[i]);
            do {
                puntuacion = sc.nextInt();
                if ((puntuacion >= 1000) && (puntuacion <= 2800)) {
                    puntuaciones[i] = puntuacion;
                    break;
                }
                System.out.print("Debe de tener una puntuación entre 1000 y 2800: ");
            } while (1 == 1);
            i++;
        }

        i = 0;
        while (pasada < puntuaciones.length) {
            while (i < puntuaciones.length - pasada) {
                if (puntuaciones[i] > puntuaciones[i + 1]) {
                    auxiliar = puntuaciones[i];
                    puntuaciones[i] = puntuaciones[i + 1];
                    puntuaciones[i + 1] = auxiliar;
                }
                i++;
            }
            pasada++;
        }

        System.out.println(Arrays.toString(puntuaciones));
    }
}