package fichaPratica02;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {

        // Importar Scanner + Leitura do teclado
        Scanner input = new Scanner(System.in);

        // Apresentar as variáveis
        double nota1, nota2, nota3, mediaPonderada;

        // Ler nota 1
        System.out.print("Digite a nota 1: ");
        nota1 = input.nextDouble();

        // Ler a nota 2
        System.out.print("Digite a nota 2: ");
        nota2 = input.nextDouble();

        // Ler a nota 3
        System.out.print("Digite a nota 3: ");
        nota3 = input.nextDouble();

        // Calcular a média Ponderada
        mediaPonderada = (nota1 * 0.25) + (nota2 * 0.35) + (nota3 * 0.40);
        // Apresentar média
        System.out.print("-Média: " + mediaPonderada);

        if (mediaPonderada > 9.5) {
            System.out.println("APROVADO");
        } else {
            System.out.println("REPROVADO");
        }

        }
    }
