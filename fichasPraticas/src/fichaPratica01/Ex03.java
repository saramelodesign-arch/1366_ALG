package fichaPratica01;

import java.util.Scanner;

public class Ex03 {

    public static void main(String[] args) {

        // Importar o Scanner
        Scanner input = new Scanner(System.in);

        // Declarar as variaveis
        int num1, num2, Area, Perimetro;

        // Ler o numero 1
        System.out.print ("Digite o primeiro numero: ");
        num1= input.nextInt();

        //Ler o numero 2
        System.out.print("Digite o segundo numero: ");
        num2= input.nextInt();

        // Calcular a area
        Area = num1 * num2;
        // Apresentar a area
        System.out.println (" Area: " + Area);

        // Calcular o perimetro
        Perimetro = 2 * (num1 + num2);
        // Apresentar o perimetro
        System.out.print(" Perimetro:  " + Perimetro);
    }
}
