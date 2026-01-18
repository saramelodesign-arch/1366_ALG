package plExtra;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int base, expoente;
        int resultado = 1;

        System.out.println("Introduza o primeiro número:");
        base = input.nextInt();

        System.out.println("Introduza o segundo número:");
        expoente = input.nextInt();

        for (int i = 1; i <= expoente; i++) {
            resultado *= base;
        }

        System.out.println("Resultado: " + resultado);

        input.close();
    }
}
