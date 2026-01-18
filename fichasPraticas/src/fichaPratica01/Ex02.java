import java.util.Scanner;

public class Ex02 {

    public static void main(String[] args) {

        //Importar o Scanner
        Scanner input = new Scanner(System.in);

        // Declarar as variaveis
        int num1, num2, soma, subtracao, multiplicacao, divisao;

        // Ler o numero1
        System.out.println("introduza o primeiro numero:  ");
        num1 = input.nextInt();

        // Ler o numero2
        System.out.println("introduza o segundo numero:  ");
        num2 = input.nextInt();

        // Calcular a soma
        soma = num1 + num2;
        // Apresentar a soma
        System.out.println("soma:  " + soma);

        // Calcular a subtracao
        subtracao = num1 - num2;
        // Apresentar a subtracao
        System.out.println("subtracao:  " + subtracao);

        // Calcular a multiplicacao
        multiplicacao = num1 * num2;
        // Apresentar a multiplicacao
        System.out.println("multiplicacao: " + multiplicacao);

        //calcular a divisao
        divisao = num1 / num2;
        // Apresentar a divisao
        System.out.println("divisao: " + divisao);



    }
}
