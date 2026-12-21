/*
Menú para la consulta médica, hay x sillas:
1. Pasa el siguiente en la lista.
2. Llega una nueva persona.
3. Muestra la lista de espera.
4. Entra alguien de urgencia.
5. Salir.
 */
package UD6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class UD6_zTClase03_ConsultaMedica_VFaberoAmaya {
    public static void main(String[] args) {

        final int TAMANO_SALA;
        boolean nuevoPaciente, verLista, recibirPaciente, llegaUrgencia, salir, error;
        int contadorPacientes, contadorUrgencia, opcion, i, k;
        String enConsulta, line;
        String[] pacientesNormal, pacientesUrgencia;
        Scanner sc = new Scanner(System.in);

        TAMANO_SALA = 10;
        line = "=";
        error = false;
        salir = false;
        nuevoPaciente = false;
        verLista = false;
        recibirPaciente = false;
        llegaUrgencia = false;
        contadorPacientes = 0;
        contadorUrgencia = 0;
        enConsulta = null;
        pacientesNormal = new String[TAMANO_SALA];
        pacientesUrgencia = new String[0];

        while (!salir) {
            System.out.printf("%s \uD83E\uDDB7\uD83E\uDEA5 CONSULTA DE ODONTOLOGÍA \uD83E\uDEA5\uD83E\uDDB7 %s%n", line.repeat(8), line.repeat(8));
            System.out.printf("1. Llega un nuevo paciente.%n");
            System.out.printf("2. ver lista de pacientes.%n");
            System.out.printf("3. Recibir el siguiente paciente.%n");
            System.out.printf("4. Llega una urgencia (se atiende el siguiente).%n");
            System.out.printf("0. Salir.%n");
            System.out.printf("Introduzca la opción que desea: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> nuevoPaciente = true;
                case 2 -> verLista = true;
                case 3 -> recibirPaciente = true;
                case 4 -> llegaUrgencia = true;
                case 0 -> salir = true;
                default -> error = true;
            }
            System.out.printf("%s%n", line.repeat(50));
            if (nuevoPaciente) {
                nuevoPaciente = false;
                if ((contadorPacientes + contadorUrgencia) >= 10) {
                    System.out.println("No se pueden añadir pacientes a la lista, ya está completa.");
                    continue;
                }
                System.out.printf("Dime el nombre del paciente que quieres añadir a la lista, se añadirá a la posición %d: ", (contadorPacientes + contadorUrgencia + 1));
                sc.nextLine();
                pacientesNormal[contadorPacientes] = sc.nextLine();
                contadorPacientes++;
            }
            if (verLista) {
                verLista = false;
                i = 0;
                System.out.printf("En consulta: ");
                if (enConsulta == null) {
                    System.out.printf("no hay ningún paciente.%n");
                } else {
                    System.out.printf("%s.%n", enConsulta);
                }
                if ((contadorPacientes + contadorUrgencia) == 0) {
                    System.out.printf("No hay pacientes en lista de espera por el momento.%n");
                }
                if (contadorUrgencia >= 1) {
                    while ((i < contadorUrgencia) && (pacientesUrgencia[i] != null)) {
                        System.out.printf("%d. %s (\uD83D\uDEA8 URGENCIA \uD83D\uDEA8).%n", (i + 1), pacientesUrgencia[i]);
                        i++;
                    }
                }
                k = i;
                i = 0;
                if (contadorPacientes >= 1) {
                    while ((i < contadorPacientes) && (pacientesNormal[i] != null)) {
                        System.out.printf("%d. %s.%n", (k + i + 1), pacientesNormal[i]);
                        i++;
                    }
                }
            }
            if (recibirPaciente) {
                recibirPaciente = false;
                if ((contadorPacientes + contadorUrgencia) == 0) {
                    System.out.println("No hay pacientes a los que atender.");
                    enConsulta = null;
                    continue;
                }
                if (contadorUrgencia >= 1) {
                    enConsulta = pacientesUrgencia[0];
                    System.out.printf("Pasa a la consulta: %s.%n", enConsulta);
                    for (int j = 0; j < pacientesUrgencia.length - 1; j++) {
                        pacientesUrgencia[j] = pacientesUrgencia[j + 1];
                    }
                    pacientesUrgencia = Arrays.copyOf(pacientesUrgencia, pacientesUrgencia.length - 1);
                    contadorUrgencia--;
                    continue;
                }
                enConsulta = pacientesNormal[0];
                System.out.printf("Pasa a la consulta: %s.%n", enConsulta);
                for (int j = 0; j < pacientesNormal.length - 1; j++) {
                    pacientesNormal[j] = pacientesNormal[j + 1];
                }
                contadorPacientes--;
            }
            if (llegaUrgencia) {
                llegaUrgencia = false;
                pacientesUrgencia = Arrays.copyOf(pacientesUrgencia, pacientesUrgencia.length + 1);
                System.out.printf("Dime el nombre del paciente que llega de urgencia: ");
                sc.nextLine();
                pacientesUrgencia[contadorUrgencia] = sc.nextLine();
                contadorUrgencia++;
            }
            if (error) {
                System.out.println("Opción incorrecta, por favor, responda con un número del 0 al 4.");
                error = false;
            }
        }
        System.out.println("Programa cerrado con éxito.");
        System.out.printf("%s%n", line.repeat(50));
    }
}