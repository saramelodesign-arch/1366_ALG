package fichaPratica03;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numero;
        int contador = 2;

        System.out.println("Introduza um número:");
        numero = input.nextInt();

        while (contador <= numero) {
            System.out.println(contador);
            contador += 2;
        }

        input.close();
    }
}
