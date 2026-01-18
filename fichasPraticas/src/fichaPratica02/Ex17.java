package fichaPratica02;

import java.util.Scanner;

public class Ex17 {
    public static void main(String[] args) {

        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variáveis
        double saldoMedio;
        double credito;

        // Ler o saldo médio do cliente
        System.out.println("Introduza o saldo médio do último ano:");
        saldoMedio = input.nextDouble();

        // Calcular o valor do crédito de acordo com o saldo médio
        if (saldoMedio >= 0 && saldoMedio <= 2000) {
            credito = 0;
        } else if (saldoMedio > 2000 && saldoMedio <= 4000) {
            credito = saldoMedio * 0.20;
        } else if (saldoMedio > 4000 && saldoMedio <= 6000) {
            credito = saldoMedio * 0.30;
        } else {
            credito = saldoMedio * 0.40;
        }

        // Mostrar o resultado
        System.out.println("Saldo médio: " + saldoMedio + " euros");
        System.out.println("Valor do crédito especial: " + credito + " euros");

        // Fechar Scanner
        input.close();
    }
}
