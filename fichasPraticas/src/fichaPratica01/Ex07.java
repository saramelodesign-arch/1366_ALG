package fichaPratica01;

import java.util.Scanner;

public class Ex07
{
    public static void main(String[] args)
    {

// Importar o Scanner e leitura do teclado
Scanner input = new Scanner(System.in);


// Apresentar as variaveis
double preco1, preco2, preco3, soma, desconto, precofinal;


// Ler e apresentar o preco1
System.out.print("Digite o primeiro preco: ");
preco1 = input.nextInt();


// Ler e apresentar o preco2
System.out.print("Digite o segundo preco: ");
preco2 = input.nextInt();


// Ler e apresentar o preco1
System.out.print("Digite o terceiro preco: ");
preco3 = input.nextInt();


// Ler e apresentar a soma
System.out.print("preco1+preco2+preco3: ");
soma = input.nextInt();

// Ler e apresentar o preço final = soma - desconto 10%
System.out.print("soma*0.1: ");
precofinal=input.nextDouble();



    }
}
