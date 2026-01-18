package fichaPratica02;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {

        //Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variaveis
        double num1, num2, resultado;
        String operacao;

        // Ler numero
        System.out.print("Introduza o primeiro numero: ");
        num1 = input.nextDouble();

        System.out.print("Introduza o segundo numero: ");
        num2 = input.nextDouble();

        // Ler operacao aritmetica
        System.out.print("Operação pretendida ( + - * / ): ");
        operacao = input.next();

        switch(operacao) {
            case "+": //Soma
                resultado = num1 + num2;
                System.out.println("Soma: " + resultado);
                break;

            case "-": // Subtracao
                resultado = num1 - num2;
                System.out.println("Subtração: " + resultado);
                break;

            case "*": // Multiplicacao
                resultado = num1 * num2;
                System.out.println("Multiplicação: " + resultado);
                break;

            case "/": // Divisao
                resultado = num1 / num2;
                System.out.println("Divisão: " + resultado);
                break;

        }

    }
}