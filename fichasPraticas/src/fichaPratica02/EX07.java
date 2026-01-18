package fichaPratica02;

import java.util.Scanner;

public class EX07 {

    public static void main(String[] args) {


        // Importar Scanner + Ler o teclado
        Scanner input = new Scanner(System.in);

        // Apresentar as variaveis
        int numero;

        // Ler num1
        System.out.print("-Introduza um número:   ");
        numero = input.nextInt();

        // Apresentar se é par ou impar
        if (numero % 2 == 0) {
            System.out.println("O número é par");
        } else {
            System.out.println("O número é ímpar");
        }
    }
}


