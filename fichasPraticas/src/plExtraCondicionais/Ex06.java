package plExtraCondicionais;

import java.util.Scanner;

public class Ex06 { //Ano bissexto
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int ano;

        System.out.println("Insira o ano:");
        ano = input.nextInt();

        if (ano % 4 == 0) {
            System.out.println("É bissexto.");
        } else {
            System.out.println("Não é bissexto.");
        }

        input.close();
    }
}
