package fichaPratica02;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {

        // Importar o Scanner - Leitura do teclado
        Scanner input = new Scanner(System.in);

        // Apresentar as variaveis
        double salario, taxa1, taxa2, taxa3, taxa4;

        // Ler salario
        System.out.println("Introduza o seu salario:");
        salario = input.nextDouble();

        // Imprimir o salario + taxa
        if (salario <= 15000) {
            // Aqui o salario é <=15000 + taxa1
            taxa1 = salario * 0.2;
            System.out.println("20% taxa: " + taxa1);

        }
        if (salario > 15000 && salario <= 20000) {
            //Aqui o salario é >= 15000 e <= 20000 + taxa2
            taxa2 = salario * 0.3;
            System.out.println("30% taxa: " + taxa2);

        }
        if (salario > 20000 && salario <= 25000) {
            //Aqui o salario é >= 15000 e <= 20000 + taxa3
            taxa3 = salario * 0.35;
            System.out.println("35% taxa: " + taxa3);

        }
        if (salario > 25000) {
            // Aqui o salario é >25000 + taxa4
            taxa4 = salario * 0.4;
            System.out.println("40% taxa: " + taxa4);
        }
    }
}