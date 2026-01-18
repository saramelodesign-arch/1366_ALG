package plExtra;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numero;
        int positivos = 0;
        int negativos = 0;

        do {
            System.out.println("Introduza um número (0 para terminar):");
            numero = input.nextInt();

            if (numero > 0) positivos++;
            else if (numero < 0) negativos++;

        } while (numero != 0);

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);

        input.close();
    }
}
