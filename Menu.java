import java.util.Scanner;

public class Menu {

    private final ExchangeService exchangeService = new ExchangeService();
    private final Scanner scanner = new Scanner(System.in);

    public void exibirMenu() {

        int opcao = 0;

        while (opcao != 7) {

            System.out.println("\n===== CONVERSOR DE MOEDAS =====");
            System.out.println("1 - USD para BRL");
            System.out.println("2 - BRL para USD");
            System.out.println("3 - USD para EUR");
            System.out.println("4 - EUR para USD");
            System.out.println("5 - BRL para EUR");
            System.out.println("6 - EUR para BRL");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao >= 1 && opcao <= 6) {
                realizarConversao(opcao);
            }
        }

        System.out.println("Encerrando aplicação...");
    }

    private void realizarConversao(int opcao) {

        try {

            System.out.print("Digite o valor: ");
            double valor = scanner.nextDouble();

            String base = "";
            String destino = "";

            switch (opcao) {
                case 1 -> { base = "USD"; destino = "BRL"; }
                case 2 -> { base = "BRL"; destino = "USD"; }
                case 3 -> { base = "USD"; destino = "EUR"; }
                case 4 -> { base = "EUR"; destino = "USD"; }
                case 5 -> { base = "BRL"; destino = "EUR"; }
                case 6 -> { base = "EUR"; destino = "BRL"; }
            }

            double taxa = exchangeService.getRate(base, destino);
            double resultado = valor * taxa;

            System.out.printf("Valor convertido: %.2f %s%n", resultado, destino);

        } catch (Exception e) {
            System.out.println("Erro ao realizar conversão: " + e.getMessage());
        }
    }
}