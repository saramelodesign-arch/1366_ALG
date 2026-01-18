package fichaPratica02;

import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {

// Importar Scanner + leitura do teclado
        Scanner input = new Scanner(System.in);

// Declarar variaveis
        int num1, num2, num3, menor, meio, maior;
        String opcao;
// Ler os 3 números
        System.out.print("Introduza o primeiro numero: ");
        num1 = input.nextInt();

        System.out.print("Introduza o segundo numero: ");
        num2 = input.nextInt();

        System.out.print("Introduza o terceiro numero: ");
        num3 = input.nextInt();

// Ler a opção
        System.out.print("Quer ordem crescente (C) ou Decrescente (D): ");
        opcao = input.next();

// Descobrir o menor
        if (num1 <= num2 && num1 <= num3) {
            menor = num1;
        } else if (num2 <= num1 && num2 <= num3) {
            menor = num2;
        } else {
            menor = num3;
        }

// Descobrir o maior
        if (num1 >= num2 && num1 >= num3) {
            maior = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            maior = num2;
        } else {
            maior = num3;
        }

    // O do meio é o que sobra
        meio = (num1 + num2 + num3) - (menor + maior);

    // Mostrar resultado
        switch (opcao) {
            case "C":
            case "c":
                System.out.println("Ordem crescente: " + menor + " " + meio + " " + maior);
                break;
            case "D":
            case "d":
                System.out.println("Ordem decrescente: " + maior + " " + meio + " " + menor);
                break;
            default:
                System.out.println("Opção inválida!");
        }


    }
}