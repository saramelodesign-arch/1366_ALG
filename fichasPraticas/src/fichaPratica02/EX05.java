package fichaPratica02;

import java.util.Scanner;

public class EX05 {
    public static void main(String[] args) {

        // Importar Scanner + Ler teclado
        Scanner input = new Scanner(System.in);

        // Apresentar as variàveis
        int num1, num2;

        // Ler num1
        System.out.print("Introduza um número:   ");
        num1 = input.nextInt();

        // Ler num2
        System.out.print("Introduza um número:   ");
        num2 = input.nextInt();

        // Apresentar o menor e depois o maior
        if (num1 < num2) {
            System.out.print("-  " + num1 + "  " + num2);
        }else {
            System.out.print("-  " + num2 + "  " + num1);
        }



    }
}
