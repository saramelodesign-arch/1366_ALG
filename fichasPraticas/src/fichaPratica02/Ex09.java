package fichaPratica02;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {

        // Importar Scanner + ler o teclado
        Scanner input = new Scanner(System.in);

        // Apresentar as variáveis
        int num1 = 0, num2 = 0, num3 = 0;

        // Ler número 1
        System.out.print("Introduz o primeiro numero: ");
        num1 = input.nextInt();

        // Ler número 2
        System.out.print("Introduz o segundo numero: ");
        num2 = input.nextInt();

        // Ler número 3
        System.out.print("Introduzo o terceiro numero: ");
        num3 = input.nextInt();

        // ler e apresentar o número menor
        if (num1 < num2 && num1 < num3) {
            System.out.print("Menor: " + num1);

        }
        if (num2 < num3 && num2 < num3) {
            System.out.print("Menor:  " + num2);

            }
            if (num3 < num2 && num3 < num1) {
                System.out.print("Menor:  " + num3);
            }
        }
    }