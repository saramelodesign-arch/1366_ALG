package fichaPratica03;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {

        // Importar Scanner e leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variáveis
        int inicio;
        int fim;
        int contador;

        // Ler o valor inicial do intervalo
        System.out.println("Introduza o número de início:");
        inicio = input.nextInt();

        // Ler o valor final do intervalo
        System.out.println("Introduza o número de fim:");
        fim = input.nextInt();

        // Inicializar o contador com o valor inicial
        contador = inicio;

        // Imprimir os números no intervalo
        while (contador <= fim) {
            System.out.println(contador);
            contador++;
        }

        // Fechar Scanner
        input.close();
    }
}
