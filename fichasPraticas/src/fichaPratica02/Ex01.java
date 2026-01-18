package fichaPratica02;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {

        //Importar o Scanner - Leitura do teclado
        Scanner input = new Scanner(System.in);

        // Apresentar as variaveis
        int num1, num2;

        // Ler num1
        System.out.println("Digite o primeiro valor: ");
        num1 = input.nextInt();

        // Ler num2
        System.out.println("Digite o segundo valor: ");
        num2 = input.nextInt();

        //Imprimir o maior dos dois
        if (num1 > num2) {
            //Aqui dentro, o num1 é o maior
            System.out.println("Maior:" + num1);
        } else {
            //Aqui dentro, o num2 é o maior
            System.out.println("Maior:" + num2);
        }
    }
}


