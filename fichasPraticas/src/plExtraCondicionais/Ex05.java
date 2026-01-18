package plExtraCondicionais;

import java.util.Scanner;

public class Ex05 { //Jogo de adivinhação (2 tentativas)
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numeroMisterioso = 31; // número definido
        int tentativa;

        // Primeira tentativa
        System.out.println("Adivinhe o número (1 a 100):");
        tentativa = input.nextInt();

        if (tentativa == numeroMisterioso) {
            System.out.println("Boa! Ganhou o jogo!");
        } else {
            if (tentativa < numeroMisterioso) {
                System.out.println("Muito baixo.");
            } else {
                System.out.println("Muito alto.");
            }

            // Segunda tentativa
            System.out.println("Adivinhe o número (1 a 100):");
            tentativa = input.nextInt();

            if (tentativa == numeroMisterioso) {
                System.out.println("Boa! Ganhou o jogo!");
            } else {
                System.out.println("Ficaste sem tentativas...");
            }
        }

        input.close();
    }
}
