package fichaPratica03;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int limite, num = 1;

        System.out.print("Introduza um número: ");
        limite = input.nextInt();


        while (num <= limite) {
            System.out.println(num);
            num = num + 1;
        }

        input.close();
    }
}