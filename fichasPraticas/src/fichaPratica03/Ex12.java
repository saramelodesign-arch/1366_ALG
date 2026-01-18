package fichaPratica03;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numero;
        int c1 = 0, c2 = 0, c3 = 0, c4 = 0;

        do {
            System.out.println("Introduza um número:");
            numero = input.nextInt();

            if (numero >= 0 && numero <= 25) c1++;
            else if (numero <= 50) c2++;
            else if (numero <= 75) c3++;
            else if (numero <= 100) c4++;

        } while (numero >= 0);

        System.out.println("[0-25]: " + c1);
        System.out.println("[26-50]: " + c2);
        System.out.println("[51-75]: " + c3);
        System.out.println("[76-100]: " + c4);

        input.close();
    }
}
