package plExtra;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numero;
        int soma = 0;

        System.out.println("Introduza um número:");
        numero = input.nextInt();

        while (numero != 0) {
            soma += numero % 10;
            numero /= 10;
        }

        System.out.println("Soma dos dígitos: " + soma);

        input.close();
    }
}
