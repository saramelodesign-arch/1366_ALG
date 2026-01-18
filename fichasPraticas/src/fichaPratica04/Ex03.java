package fichaPratica04;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {

        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variáveis
        int numeroSecreto;
        int tentativa;
        int tentativas = 0;

        // Jogador 1 insere o número
        System.out.println("Jogador 1 - Introduza um número entre 0 e 100:");
        numeroSecreto = input.nextInt();

        // Jogador 2 tenta adivinhar
        do {
            System.out.println("Jogador 2 - Tente adivinhar o número:");
            tentativa = input.nextInt();
            tentativas++;

            if (tentativa < numeroSecreto) {
                System.out.println("O número é maior.");
            } else if (tentativa > numeroSecreto) {
                System.out.println("O número é menor.");
            }

        } while (tentativa != numeroSecreto);

        // Mostrar resultado final
        System.out.println("Acertou!");
        System.out.println("Número de tentativas: " + tentativas);

        // Fechar Scanner
        input.close();
    }
}
