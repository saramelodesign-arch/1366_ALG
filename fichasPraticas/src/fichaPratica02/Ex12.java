package fichaPratica02;

import java.util.Scanner;

public class Ex12 {
    private static Scanner input;

    public static void main(String[] args) {


        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variaveis
        String criar, atualizar, eliminar, sair;
        int opcao;

        // Apresentar Menu
        System.out.println("Menu:");
        System.out.println("1 - Criar");
        System.out.println("2 - Atualizar");
        System.out.println("3 - Eliminar");
        System.out.println("4 - Sair");

        // Ler opção
        System.out.print("Escolha uma opcao: ");
        opcao = input.nextInt();

        // Se o utilizador escolher 1,2 ou 3, o programa imprime a opção correspondente
        // Se for 1 escreve "Criar"
        if (opcao == 1) {
            System.out.println("Criar");

            // Se for 2 escreve "Atualizar"
        } else if (opcao == 2) {
            System.out.println("Atualizar");
            
            // Se for 3 escreve "Eliminar"
        } else if (opcao == 3) {
            System.out.println("Eliminar");
            
            // Se escolher 4, o programa não faz nada (termina)
        } else if (opcao == 4) {
            System.out.println("Sair");

            // Não faz nada + programa termina
        } else {
            System.out.println("Opção inválida");

        }

        // Senão inserir outro número deve aparecer uma mensagem de opção inválida
    }
}