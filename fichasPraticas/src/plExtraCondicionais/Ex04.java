package plExtraCondicionais;

import java.util.Scanner;

public class Ex04 { //VOGAL OU CONSOANTE
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char letra;

        System.out.println("Introduza uma letra (minúscula):");
        letra = input.next().charAt(0);

        if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
            System.out.println("É uma vogal.");
        } else {
            System.out.println("É uma consoante.");
        }

        input.close();
    }
}
