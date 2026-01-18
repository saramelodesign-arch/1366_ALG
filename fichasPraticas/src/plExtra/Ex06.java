package plExtra;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numero;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        do {
            System.out.println("Introduza um número (0 para terminar):");
            numero = input.nextInt();

            if (numero != 0) {
                if (numero > maior) maior = numero;
                if (numero < menor) menor = numero;
            }

        } while (numero != 0);

        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);

        input.close();
    }
}
