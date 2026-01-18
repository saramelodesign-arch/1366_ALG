package fichaPratica02;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {

        // Importar o Scanner - Leitura do teclado
        Scanner input = new Scanner(System.in);

        // Apresentar as variaveis
        double salario, taxa1, taxa2;

        // Ler salario anual
        System.out.println("Introduza o seu salario:");
        salario = input.nextDouble();

        // Imprimir o salario < 15000 e salario > 15000
        if (salario < 15000) {
            // Aqui o salario é <15000
            taxa1=salario*0.2;
            System.out.println("20% taxa: " + taxa1);

        } if (salario > 15000) {
            //Aqui o salario é > 15000
            taxa2=salario*0.3;
            System.out.println("30% taxa: " + taxa2);


        }


    }
}
