/*
Programa que pregunte el número de alumnos de una clase, de la que hay que saber nombre de alumnos y nota en 3 asignaturas. Nota media de alumnos y nota media de grupo.
20261210
Hecho por: Víctor Fabero Amaya.
 */
package UD5_Bucles;

import java.util.Scanner;

public class Problema_Clase {
    public static void main(String[] args) {

        String nombre;
        boolean notaValida, nAsignaturasValido, nAlumnosValido;
        final double NOTA_MIN, NOTA_MAX;
        int numeroAlumnos, contador1, contador2, numeroAsignaturas;
        double nota, mediaAlumno, mediaClase, suma, sumaMedias;
        Scanner sc = new Scanner(System.in);

        notaValida = false;
        nAsignaturasValido = false;
        nAlumnosValido = false;
        NOTA_MIN = 0;
        NOTA_MAX = 10;
        contador1 = 0;
        sumaMedias = 0;
        numeroAlumnos = 0;
        numeroAsignaturas = 0;

        while (!nAlumnosValido) {
            System.out.print("Introduce cuántos alumnos hay en la clase: ");
            numeroAlumnos = sc.nextInt();
            if (numeroAlumnos > 0) {
                nAlumnosValido = true;
            } else {
                System.out.println("Número de alumnos no válido.");
            }
        }

        while (!nAsignaturasValido) {
            System.out.print("Dime ahora cuántas materias tienen: ");
            numeroAsignaturas = sc.nextInt();
            if (numeroAsignaturas > 0) {
                nAsignaturasValido = true;
            } else {
                System.out.println("Número de materias no válido.");
            }
        }

        while (contador1 < numeroAlumnos) {
            suma = 0;
            contador2 = 0;
            if (contador1 == 0) {
                System.out.printf("%nIntroduce el nombre del alumno: ");
            } else {
                System.out.printf("%nIntroduce el nombre del siguiente alumno: ");
            }
            nombre = sc.nextLine();
            sc.nextLine();
            while (contador2 < numeroAsignaturas) {
                System.out.printf("Nota en la materia %d: ", contador2 + 1);
                nota = sc.nextDouble();
                while (!notaValida) {
                    if ((nota < NOTA_MIN) || (nota > NOTA_MAX)) {
                        System.out.println("Nota no válida.");
                        contador2--;
                        notaValida = true;
                    } else {
                        notaValida = true;
                    }
                }
                suma += nota;
                contador2++;
            }
            mediaAlumno = suma / numeroAsignaturas;

            System.out.printf("La media de %s es un %.2f.", nombre, mediaAlumno);
            sumaMedias += mediaAlumno;
            contador1++;
            System.out.println();
        }

        mediaClase = sumaMedias / numeroAlumnos;
        System.out.printf("%nLa media de la clase es un %.2f.", mediaClase);
    }
}