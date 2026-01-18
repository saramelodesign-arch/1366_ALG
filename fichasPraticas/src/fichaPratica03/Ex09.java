package fichaPratica03;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numero;
        int soma = 0;
        int contador = 0;

        do {
            System.out.println("Introduza um número:");
            numero = input.nextInt();

            if (numero != -1) {
                soma += numero;
                contador++;
            }
        } while (numero != -1);

        System.out.println("Média: " + (soma / contador));

        input.close();
    }
}
