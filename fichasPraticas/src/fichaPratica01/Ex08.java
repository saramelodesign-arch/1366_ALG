package fichaPratica01;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        // Importar o Scanner + Leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar as variaveis
        int minutos1, segundos1, minutos2, segundos2, minutos3, segundos3;
        int minutos4, segundos4 = 0, minutos5, segundos5;
        int totalSegundos;

        // Iniciar com o total se segundos com 0
        totalSegundos = 0;

        // Ler as variaveis de cada música

        // Ler musica 1
        // Ler os minutos
        System.out.print("-Introduza minutos da música 1: ");
        minutos1 = input.nextInt();
        // Ler os segundos
        System.out.print("-Introduza segundos da música 1: ");
        segundos1 = input.nextInt();
        // Somar segundos
        totalSegundos += (minutos1 * 60) + segundos1;


        // Ler musica 2
        // Ler os minutos
        System.out.print("-Introduza minutos da música 2: ");
        minutos2 = input.nextInt();
        // Ler os segundos
        System.out.print("-Introduza segundos da música 2: ");
        segundos2 = input.nextInt();
        // Somar os segundos
        totalSegundos += (minutos2 * 60) + segundos2;


        // Ler musica 3
        // Ler os minutos
        System.out.print("-Introduza minutos da música 3: ");
        minutos3 = input.nextInt();
        // Ler os segundos
        System.out.print("-Introduza segundos da música 3: ");
        segundos3 = input.nextInt();
        // Somar os segundos
        totalSegundos += (minutos3 * 60) + segundos3;

        // Ler musica
        // Ler os minutos
        System.out.print("-Introduza minutos da música 4: ");
        minutos4 = input.nextInt();
        // Ler os segundos
        System.out.print("-Introduza segundos da música 4: ");
        minutos4 = input.nextInt();
        // Somar os segundos
        totalSegundos += (minutos4 * 60) + segundos4;


        // Ler musica 5
        // Ler minutos
        System.out.print("-Introduza minutos da música 5: ");
        minutos5 = input.nextInt();
        // Ler os segundos
        System.out.print("-Introduza segundos da música 5: ");
        segundos5 = input.nextInt();
        // Somar os segundos
        totalSegundos += (minutos5 * 60) + segundos5;

        // Converter o total de segundos para horas, minutos e segundos
        int horas = totalSegundos / 3600; // Divide total de segundos por 3600 (segundos em uma hora)
        int minutos = (totalSegundos - (horas * 3600)) / 60; // Subtrai as horas e divide o restante por 60 para minutos
        int segundos = totalSegundos - (horas * 3600) - (minutos * 60); // Subtrai as horas e minutos para encontrar os segundos restantes


        // Apresentar duração total do album em formato hh:mm:ss
        System.out.println("Duração total do álbum: " + horas + ":" + minutos + ":" + segundos);
    }
}