package fichaPratica01;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {

    // Importar o Scanner + Leitura do teclado
    Scanner input = new Scanner(System.in);

    // Declarar as variaveis
    double Pi = 3.14, raio, Area;

    // Ler o raio
    System.out.print("Digite o raio: ");
    raio = input.nextDouble();

    // Apresentar a circunferencia



    // Calcular e apresentar a area
    Area = Pi * (raio * raio);
    System.out.println("Area: " + Area);

    }
}
