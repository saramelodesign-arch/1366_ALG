package fichaPratica03;

import java.util.Scanner;

public class Ciclos {
    public static void main(String[] args) {

        // Criar Scanner + leitura do teclado
        Scanner sc = new Scanner(System.in);

        //Declarar as variáveis
        int inicio = 10, fim = 30, salto = 10;

        while (inicio<= fim) {
            System.out.println(inicio);
            inicio = inicio + salto;
        }
    }
}
