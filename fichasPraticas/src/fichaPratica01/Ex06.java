package fichaPratica01;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {

// Importar o Scanner e leitura do teclado
Scanner input = new Scanner(System.in);

// Apresentar as variaveis
int valor1, valor2;

// Ler e apresentar o valor1
System.out.print("Digite o primeiro valor: ");
valor1 = input.nextInt();

// Ler e apresentar o valor2
System.out.print("Digite o segundo valor: ");
valor2 = input.nextInt();

// Trocar os valores
 valor1= valor1+valor2;
 valor2= valor1-valor2;
 valor1= valor1-valor2;

// Apresentar os valores trocados
System.out.println("// valor1:" + valor1);
System.out.print("// valor2:" + valor2);


    }
}
