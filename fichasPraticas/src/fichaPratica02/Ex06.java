package fichaPratica02;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {

    // Importar Scanner + ler o teclado
    Scanner input = new Scanner(System.in);

    // Apresentar as variaveis
    int num1, num2;

    // Ler num1
        System.out.print("-Introduza um número:   ");
    num1 = input.nextInt();

    // Ler num2
        System.out.print("- Introduza um número:   ");
    num2 = input.nextInt();

    // Apresentar o maior e depois o menor
        if (num1 > num2) {
        System.out.print("-  " + num1 + "  " + num2);
    }else {
        System.out.print("-  " + num2 + "  " + num1);
    }
}
}

