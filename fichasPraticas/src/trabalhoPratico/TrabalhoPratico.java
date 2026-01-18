package trabalhoPratico;

import java.util.Scanner;

public class TrabalhoPratico {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ---------- DADOS FIXOS ----------
        // Produtos
        int[] codigos = {444, 555, 777, 888};
        String[] nomes = {"Água", "Batatas", "Cenouras", "Bolachas"};
        double[] precos = {0.50, 0.10, 0.05, 1.50};
        String[] categorias = {"Bebidas", "Legumes", "Legumes", "Snacks"};

        // Stock por loja [loja][produto]
        int[][] stock = new int[2][4]; // inicia tudo a 0

        // Logins
        String userLoja1 = "admin01";
        String passLoja1 = "pass123";
        String userLoja2 = "admin02";
        String passLoja2 = "pass456";

        boolean programaAtivo = true;

        // ---------- LOGIN ----------
        while (programaAtivo) {

            System.out.println("Username:");
            String username = input.nextLine();

            if (username.equalsIgnoreCase("sair")) {
                programaAtivo = false;
                break;
            }

            System.out.println("Password:");
            String password = input.nextLine();

            int lojaAtual = -1;

            if (username.equals(userLoja1) && password.equals(passLoja1)) {
                lojaAtual = 0;
            } else if (username.equals(userLoja2) && password.equals(passLoja2)) {
                lojaAtual = 1;
            } else {
                System.out.println("LOGIN ERRADO\n");
                continue;
            }

            boolean sessaoAtiva = true;

            // ---------- MENU ----------
            while (sessaoAtiva) {

                System.out.println("\nBEM-VIND@ à LOJA " + (lojaAtual + 1));
                System.out.println("1. Consultar Stock");
                System.out.println("2. Adquirir");
                System.out.println("3. Vender");
                System.out.println("4. Transferir");
                System.out.println("5. Calcular Total Loja");
                System.out.println("6. Calcular Total Lojas");
                System.out.println("7. Loja com Maior Valor");
                System.out.println("8. Logout");
                System.out.print("Selecione a sua opção: ");

                int opcao = input.nextInt();

                switch (opcao) {

                    // 1. Consultar Stock
                    case 1:
                        for (int i = 0; i < codigos.length; i++) {
                            System.out.println(
                                    codigos[i] + " | " +
                                            nomes[i] + " | " +
                                            precos[i] + "€ | Categoria: " +
                                            categorias[i] + " | Stock: " +
                                            stock[lojaAtual][i]
                            );
                        }
                        break;

                    // 2. Adquirir
                    case 2:
                        System.out.println("Código:");
                        int codAdd = input.nextInt();
                        System.out.println("Quantidade:");
                        int qtdAdd = input.nextInt();

                        for (int i = 0; i < codigos.length; i++) {
                            if (codigos[i] == codAdd) {
                                stock[lojaAtual][i] += qtdAdd;
                                System.out.println("Stock atualizado.");
                            }
                        }
                        break;

                    // 3. Vender
                    case 3:
                        System.out.println("Código:");
                        int codVend = input.nextInt();
                        System.out.println("Quantidade:");
                        int qtdVend = input.nextInt();

                        for (int i = 0; i < codigos.length; i++) {
                            if (codigos[i] == codVend) {
                                if (stock[lojaAtual][i] >= qtdVend) {
                                    stock[lojaAtual][i] -= qtdVend;
                                    System.out.println("Venda efetuada.");
                                } else {
                                    System.out.println("Stock insuficiente.");
                                }
                            }
                        }
                        break;

                    // 4. Transferir
                    case 4:
                        int outraLoja = (lojaAtual == 0) ? 1 : 0;

                        System.out.println("TRANSFERÊNCIA PARA LOJA " + (outraLoja + 1));
                        System.out.println("Código:");
                        int codTrans = input.nextInt();
                        System.out.println("Quantidade:");
                        int qtdTrans = input.nextInt();

                        for (int i = 0; i < codigos.length; i++) {
                            if (codigos[i] == codTrans) {
                                if (stock[lojaAtual][i] >= qtdTrans) {
                                    stock[lojaAtual][i] -= qtdTrans;
                                    stock[outraLoja][i] += qtdTrans;
                                    System.out.println("Transferência feita.");
                                } else {
                                    System.out.println("Stock insuficiente.");
                                }
                            }
                        }
                        break;

                    // 5. Total loja atual
                    case 5:
                        double totalLoja = 0;
                        for (int i = 0; i < codigos.length; i++) {
                            totalLoja += stock[lojaAtual][i] * precos[i];
                        }
                        System.out.println("Total Loja Atual: " + totalLoja + "€");
                        break;

                    // 6. Total todas as lojas
                    case 6:
                        double totalGeral = 0;
                        for (int l = 0; l < 2; l++) {
                            for (int i = 0; i < codigos.length; i++) {
                                totalGeral += stock[l][i] * precos[i];
                            }
                        }
                        System.out.println("Total Todas as Lojas: " + totalGeral + "€");
                        break;

                    // 7. Loja com maior valor
                    case 7:
                        double total1 = 0, total2 = 0;

                        for (int i = 0; i < codigos.length; i++) {
                            total1 += stock[0][i] * precos[i];
                            total2 += stock[1][i] * precos[i];
                        }

                        if (total1 > total2) {
                            System.out.println("Loja 1 tem maior valor.");
                        } else if (total2 > total1) {
                            System.out.println("Loja 2 tem maior valor.");
                        } else {
                            System.out.println("As lojas têm o mesmo valor.");
                        }
                        break;

                    // 8. Logout
                    case 8:
                        sessaoAtiva = false;
                        input.nextLine(); // limpar buffer
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }
            }
        }

        input.close();
    }
}
