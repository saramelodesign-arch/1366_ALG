package fichaPratica01;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        // Importar Scanner + Leitura do teclado
        Scanner input = new Scanner(System.in);

        // Declarar variáveis
        int codigoFuncionario, dias;
        double vencimentoBase, subAlimentacao, irs, ssFunc, ssEnt, ssTotal, liquido;

        // Ler código de funcionário
        System.out.print("Código do Funcionário: ");
        codigoFuncionario = input.nextInt();

        // Ler dias trabalhados
        System.out.print("Número de dias trabalhados: ");
        dias = input.nextInt();

        // Cálculos
        vencimentoBase = 40 * dias;
        subAlimentacao = 5 * dias;
        irs = vencimentoBase * 0.10;
        ssFunc = vencimentoBase * 0.11;
        ssEnt = vencimentoBase * 0.2375;
        ssTotal = ssFunc + ssEnt;
        liquido = vencimentoBase - irs - ssFunc + subAlimentacao;

        // Apresentar cálculos
        System.out.println("a) Valor ilíquido (vencimento base): " + vencimentoBase);
        System.out.println("b) Subsídio de Alimentação: " + subAlimentacao);
        System.out.println("c) Retenção IRS: " + irs);
        System.out.println("d) Segurança Social total: " + ssTotal);
        System.out.println("e) Valor Líquido a receber: " + liquido);

        input.close(); // Boa prática
    }
}