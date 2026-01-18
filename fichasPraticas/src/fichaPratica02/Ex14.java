package fichaPratica02;

import java.util.Scanner;

public class Ex14 {
    static void main() {

// Importar Scanner + Leitura do teclado
        Scanner input = new Scanner(System.in);

// Apresentar as variaveis
        int num1, num2, num3, menor, maior, meio;

// Ler 3 números
        System.out.print("Introduza o primeiro numero: ");
        num1 = input.nextInt();

        System.out.print("Introduza o segundo numero: ");
        num2 = input.nextInt();

        System.out.print("Introduza o terceiro numero: ");
        num3 = input.nextInt();

// Descobrir o menor
        if (num1 <= num2 && num2 <= num3) {
            menor = num1;
        } else if (num2 <= num1 && num2 <= num3) {
            menor = num2;
        } else {
            menor = num3;
        }

// Descobrir o maior
        if ( num1 >= num2 && num1 >= num3) {
            maior = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            maior = num2;
        } else {
            maior = num3;
        }

// O do meio é o que sobra
        meio = (num1 + num2 + num3) - (menor + maior);

// Mostrar em ordem
        System.out.println("Números por ordem crescente:  "+ menor + meio + maior);

    }
}
