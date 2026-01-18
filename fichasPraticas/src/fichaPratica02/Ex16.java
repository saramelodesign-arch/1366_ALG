package fichaPratica02;

import java.util.Scanner;

public class Ex16 {
    public static void main(String[] args) {
        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        //Declarar as variaveis
        int valor, original, notas200, notas100, notas50, notas20, notas10, notas5;

        // Ler valor em euros
        System.out.println("Introduza o valor em Euros (múltiplo de 5):  ");
        valor = input.nextInt();

        // Guardar o valor inicial
        original = valor;
        if (valor % 5 == 0) {
            notas200 = valor / 200;
        valor = valor % 200;

        notas100 = valor / 100;
        valor = valor % 100;

        notas50 = valor / 50;
        valor = valor % 50;

        notas20 = valor / 20;
        valor = valor % 20;

        notas10 = valor / 10;
        valor = valor % 10;

        notas5 = valor / 5;
        valor = valor % 5;


// Mostrar resultado
        System.out.println("Valor lido: " + original + " euros");
        System.out.println("Notas de 200: " + notas200);
        System.out.println("Notas de 100: " + notas100);
        System.out.println("Notas de 50: " + notas50);
        System.out.println("Notas de 20: " + notas20);
        System.out.println("Notas de 10: " + notas10);
        System.out.println("Notas de 5: " + notas5);
    } else {
        System.out.println("Valor inválido! Tem de ser múltiplo de 5.");
    }
}
}