package fichaPratica04;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {

        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variável
        int opcao;

        do {
            // Mostrar menu
            System.out.println("1. Criar");
            System.out.println("2. Atualizar");
            System.out.println("3. Eliminar");
            System.out.println("4. Sair");
            System.out.println("Escolha uma opção:");

            opcao = input.nextInt();

            // Verificar opção escolhida
            if (opcao == 1) {
                System.out.println("Opção Criar selecionada.");
            } else if (opcao == 2) {
                System.out.println("Opção Atualizar selecionada.");
            } else if (opcao == 3) {
                System.out.println("Opção Eliminar selecionada.");
            } else if (opcao == 4) {
                System.out.println("A sair do programa.");
            } else {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        // Fechar Scanner
        input.close();
    }
}
