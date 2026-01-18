package fichaPratica03;

public class Ex07 {
    public static void main(String[] args) {

        int contador = 1;
        int soma = 0;

        while (contador <= 100) {
            System.out.println(contador);
            soma += contador;
            contador++;
        }

        System.out.println("Somatório: " + soma);
    }
}
