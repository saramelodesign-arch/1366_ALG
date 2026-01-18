package fichaPratica04;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {

        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variáveis
        double num1, num2, resultado;
        char operacao;
        char continuar;

        do {
            // Ler os dois números
            System.out.println("Introduza o primeiro número:");
            num1 = input.nextDouble();

            System.out.println("Introduza o segundo número:");
            num2 = input.nextDouble();

            // Ler a operação
            System.out.println("Introduza a operação (+, -, *, /):");
            operacao = input.next().charAt(0);

            // Calcular o resultado
            if (operacao == '+') {
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
            } else if (operacao == '-') {
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
            } else if (operacao == '*') {
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
            } else if (operacao == '/') {
                resultado = num1 / num2;
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Operação inválida!");
            }

            // Perguntar se deseja continuar
            System.out.println("Deseja continuar? (s/n)");
            continuar = input.next().charAt(0);

        } while (continuar == 's' || continuar == 'S');

        // Fechar Scanner
        input.close();
    }
}
