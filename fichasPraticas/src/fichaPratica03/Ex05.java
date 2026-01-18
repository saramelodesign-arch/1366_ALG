package fichaPratica03;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {

        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variáveis
        int numero;
        String mensagem;
        int contador = 0;

        // Ler o número inteiro
        System.out.println("Introduza um número:");
        numero = input.nextInt();

        // Limpar o buffer do Scanner
        input.nextLine();

        // Ler a mensagem
        System.out.println("Introduza uma mensagem:");
        mensagem = input.nextLine();

        // Imprimir a mensagem x vezes
        while (contador < numero) {
            System.out.println(mensagem);
            contador++;
        }

        // Fechar Scanner
        input.close();
    }
}
