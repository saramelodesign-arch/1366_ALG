package fichaPratica03;

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int inicio, fim, contador;

        System.out.println("Introduza o início:");
        inicio = input.nextInt();

        System.out.println("Introduza o fim:");
        fim = input.nextInt();

        contador = inicio;

        while (contador <= fim) {
            if (contador % 5 == 0) {
                System.out.println(contador);
            }
            contador++;
        }

        input.close();
    }
}
