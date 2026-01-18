package fichaPratica02;

import java.util.Scanner;

public class Ex11 {
    static void main() {

        // Importar Scanner + Leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variaveis
        double saldoAtual, valorMov, saldoFinal;

        // Ler saldo atual
        System.out.print("Introduza o saldo médio: ");
        saldoAtual = input.nextDouble();

        // Ler valor Movimento
        System.out.print("Introduza o valor a movimentar: ");
        valorMov = input.nextDouble();

        saldoFinal = saldoAtual + valorMov;

        // Se saldo final >= 0 então: operação válida
        if (saldoFinal >= 0) {
            System.out.println("Operação válida");
            System.out.println("Saldo atual:   " + saldoFinal);
            // Senão operação inválida, Saldo insuficiente
        } else {
            System.out.println("Operação inválida, Saldo Insuficiente");
            System.out.println("Saldo atual:   " + saldoAtual);
        }

    }
}
