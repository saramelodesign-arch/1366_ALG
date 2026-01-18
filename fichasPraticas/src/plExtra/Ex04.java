package plExtra;

public class Ex04 {
    public static void main(String[] args) {

        // Padrão 1 - Crescente com *
        System.out.println("Padrão 1:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        // Padrão 2 - Decrescente com *
        System.out.println("Padrão 2:");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        // Padrão 3 - Fixo com *
        System.out.println("Padrão 3:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("*****");
        }

        System.out.println();

        // Padrão 4 - Numérico crescente
        System.out.println("Padrão 4:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();

        // Padrão 5 - Numérico repetido
        System.out.println("Padrão 5:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i);
            }
            System.out.println();
        }

        System.out.println();

        // Padrão 6 - Numérico decrescente
        System.out.println("Padrão 6:");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
