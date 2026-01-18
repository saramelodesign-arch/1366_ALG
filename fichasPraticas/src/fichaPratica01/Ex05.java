package fichaPratica01;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {

    // Importar o Scanner e leitura do teclado
    Scanner input = new Scanner(System.in);

    // Apresentar as variaveis
    double num1, num2, num3, soma, Media_aritmetica, Media_ponderada;

        // Ler e apresentar o numero 1
    System.out.print("Digite o primeiro numero: ");
    num1 = input.nextDouble();

        // Ler e apresentar o numero 2
    System.out.print("Digite o segundo numero: ");
    num2 = input.nextDouble();

        // Ler e apresentar o numero 3
    System.out.print("Digite o terceiro numero: ");
    num3 = input.nextDouble();

    // Ler e apresentar a Media_aritmatica
    Media_aritmetica = (num1 + num2 + num3) / 3;
    System.out.println("Media aritmetica: " + Media_aritmetica);

    // Ler e apresentar a Media_ponderada num1*20%, num2*30%, num3*50%
    Media_ponderada = (num1*0.2 + num2*0.3 + num3*0.5);
    System.out.println("Media: "+ Media_ponderada);



    }
}
