package plExtraCondicionais;

import java.util.Scanner;

public class Ex01 { //MAIOR OU MENOR DE IDADE
    public static void main(String[] args) {

        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variável
        int idade;

        // Ler idade
        System.out.println("Introduza a idade:");
        idade = input.nextInt();

        // Verificar se é maior ou menor de idade
        if (idade >= 18) {
            System.out.println("Maior de idade.");
        } else {
            System.out.println("Menor de idade.");
        }

        // Fechar Scanner
        input.close();
    }
}
