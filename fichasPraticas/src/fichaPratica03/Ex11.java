package fichaPratica03;

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int limite, salto, contador = 0;

        System.out.println("Introduza o limite:");
        limite = input.nextInt();

        System.out.println("Introduza o salto:");
        salto = input.nextInt();

        while (contador <= limite) {
            System.out.println(contador);
            contador += salto;
        }

        input.close();
    }
}
