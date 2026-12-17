package UD6_Arrays;

import java.util.Scanner;

public class UD6_zTClase02_Palindromos_VFaberoAmaya {
    public static void main(String[] args) {

        boolean esPalindromo;
        String palindromo;
        int i, j, izquierda, derecha;
        char[] letras, delReves;
        Scanner sc = new Scanner(System.in);

        i = 0;
        esPalindromo = true;

        System.out.print("Introduzca una palabra o frase y te diré si se trata de un palíndromo: ");
        palindromo = sc.nextLine();
        letras = palindromo.toLowerCase()
                .replace(" ", "")
                .replace('á', 'a')
                .replace('é', 'e')
                .replace('í', 'i')
                .replace('ó', 'o')
                .replace('ú', 'u')
                .toCharArray();

        delReves = new char[letras.length];
        j = letras.length;

        while (i < letras.length) {
            delReves[j - 1] = letras[i];
            i++;
            j--;
        }

        izquierda = 0;
        derecha = 0;
        if ((letras.length % 2) == 0) {
            while (izquierda < letras.length / 2) {
                if (letras[izquierda] != delReves[derecha]) {
                    esPalindromo = false;
                    break;
                }
                izquierda++;
                derecha++;
            }
        }

        if ((letras.length % 2) == 1) {
            while (izquierda < (letras.length - 1) / 2) {
                if (letras[izquierda] != delReves[derecha]) {
                    esPalindromo = false;
                    break;
                }
                izquierda++;
                derecha++;
            }
        }

        if ((letras.length % 2) == 1) {
            izquierda = 0;
            derecha = 0;
            while (izquierda < (letras.length - 1) / 2) {
                if (letras[izquierda] != delReves[derecha]) {
                    esPalindromo = false;
                    break;
                }
                izquierda++;
                derecha++;
            }
        }

        if (!esPalindromo) {
            System.out.printf("\"%s\" no es una palabra o frase palíndroma.", palindromo);
            System.exit(0);
        }

        System.out.printf("\"%s\" es un palíndromo.", palindromo);
    }
}