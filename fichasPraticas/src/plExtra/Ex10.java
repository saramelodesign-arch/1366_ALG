package plExtra;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numero;
        int invertido = 0;

        System.out.println("Introduza um número:");
        numero = input.nextInt();

        while (numero != 0) {
            invertido = invertido * 10 + (numero % 10);
            numero /= 10;
        }

        System.out.println("Número invertido: " + invertido);

        input.close();
    }
}
