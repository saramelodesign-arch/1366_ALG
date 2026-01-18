package fichaPratica02;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {

        // Importar Scanner + Leitura do teclado
        Scanner input = new Scanner(System.in);

        // Apresentar as variaveis
        int lugar, pontos = 0;

        // Ler lugar
        System.out.print("Introduza o seu lugar na corrida:  ");
        lugar = input.nextInt();

        //Imprimir o lugar + pontos
        if (lugar == 1) {
            pontos = 10;
        } else if (lugar == 2) {
            pontos = 8;
        } else if (lugar == 3) {
            pontos = 6;
        } else if (lugar == 4) {
            pontos = 5;
        } else if (lugar == 5) {
            pontos = 4;
        } else if (lugar == 6) {
            pontos = 3;
        } else if (lugar == 7) {
            pontos = 2;
        } else if (lugar == 8) {
            pontos = 1;
        } // se não for 1..8, pontos fica 0

        if (pontos == 0) {
            System.out.println("- Não ganhou pontos");
        } else {
            System.out.println("- Ganhou " + pontos + " pontos");
        }
    }
}