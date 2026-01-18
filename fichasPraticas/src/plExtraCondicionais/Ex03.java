package plExtraCondicionais;

import java.util.Scanner;

public class Ex03 { //DESCONTO DE 10%
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double preco;
        double precoFinal;

        System.out.println("Introduza o preço:");
        preco = input.nextDouble();

        if (preco > 100) {
            precoFinal = preco * 0.90;
            System.out.println("Preço Final: " + precoFinal + " (10% de desconto)");
        } else {
            System.out.println("Preço Final: " + preco + " Sem desconto");
        }

        input.close();
    }
}
