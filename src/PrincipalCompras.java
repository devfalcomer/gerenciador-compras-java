import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCompras {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        List<Compras> listaCompras = new ArrayList<>();

        System.out.println("Digite o limite do cartão: ");
        double limite = leitor.nextDouble();

        while (true) {
            System.out.println("Digite a descrição da compra");
            String nomeProduto = leitor.next();

            System.out.println("Digite o valor da compra: ");
            double valorProduto = leitor.nextDouble();

            if (valorProduto <= limite) {
                limite -= valorProduto;

                Compras compras = new Compras(nomeProduto, valorProduto);
                listaCompras.add(compras);

                System.out.println("Seu limite restante é de R$" + limite);
                System.out.println("Compra realizada!");
            } else {
                System.out.println("Saldo insuficiente! Seu limite atual é de R$" + limite);
                System.out.println("Compra não realizada!");
            }
            System.out.println("Digite 0 para sair ou 1 para continuar: ");
            int opcaoEscolhida = leitor.nextInt();
            if (opcaoEscolhida == 0) {
                System.out.println("\n*** PROGRAMA ENCERRADO ***");
                if (!listaCompras.isEmpty()) {
                    listaCompras.sort(null);
                    System.out.println("\n--- RESUMO DA COMPRA (Ordenado por valor) ---");
                    for (Compras compras : listaCompras) {
                        System.out.println("- " + compras.getDescricao() + ": R$" + compras.getValor());
                    }
                    System.out.println("---------------------------------------------");
                    System.out.println("Limite final disponível: R$" + limite);
                } else {
                    System.out.println("Nenhuma compra foi realizada.");
                }
                break;
            }

        }
        leitor.close();

    }
}
