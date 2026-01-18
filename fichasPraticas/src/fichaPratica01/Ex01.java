package fichaPratica01;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2, soma;

        System.out.println("introduza o primeiro numero: ");
        num1 = input.nextInt();

        System.out.println("introduza o segundo numero: ");
        num2 = input.nextInt();

        soma = num1 + num2;
        System.out.println("soma:" + soma);
    }
    }
