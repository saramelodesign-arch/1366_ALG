package fichaPratica04;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {

        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variáveis
        int numero;
        int divisor = 1;
        int contadorDivisores = 0;

        // Ler número
        System.out.println("Introduza um número:");
        numero = input.nextInt();

        // Verificar divisores
        while (divisor <= numero) {
            if (numero % divisor == 0) {
                contadorDivisores++;
            }
            divisor++;
        }

        // Verificar se é primo
        if (contadorDivisores == 2) {
            System.out.println("O número é primo.");
        } else {
            System.out.println("O número não é primo.");
        }

        // Fechar Scanner
        input.close();
    }
}
