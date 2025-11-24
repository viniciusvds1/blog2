import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Produto> produtos = new ArrayList<>();
        List<Pedido> pedidos = new ArrayList<>();
        List<Pedido> pedidosSalvos = new ArrayList<>();
        Pedido pedidoAtual = null;

        int opcao = 0;

        while (opcao != 7) {
            System.out.println("1. Cadastrar produto");
            System.out.println("2. Listar produtos");
            System.out.println("3. Criar pedido");
            System.out.println("4. Processar pedido");
            System.out.println("5. Salvar pedido");
            System.out.println("6. Listar pedidos salvos");
            System.out.println("7. Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do produto: ");
                    String nome = sc.nextLine();
                    System.out.print("Preço do produto: ");
                    double preco = sc.nextDouble();
                     int id = produtos.size() + 1;
                    sc.nextLine();
                    produtos.add(new Produto(id,nome, preco));
                    System.out.println("Produto cadastrado!");
                    break;
                case 2:
                    System.out.println("Produtos cadastrados:");
                    for (Produto p : produtos) {
                        System.out.println(p);
                    }
                    break;
                case 3:
                    pedidoAtual = new Pedido();
                    System.out.println("Adicione produtos ao pedido (digite o índice, -1 para terminar):");
                    for (int i = 0; i < produtos.size(); i++) {
                        System.out.println(i + ": " + produtos.get(i));
                    }
                    int idx;
                    do {
                        idx = sc.nextInt();
                        if (idx >= 0 && idx < produtos.size()) {
                            pedidoAtual.produtos.add(produtos.get(idx));
                        }
                    } while (idx != -1);
                    sc.nextLine();
                    pedidos.add(pedidoAtual);
                    System.out.println("Pedido criado!");
                    break;
                case 4:
                    if (pedidoAtual != null) {
                        pedidoAtual.processado = true;
                        System.out.println("Pedido processado!");
                    } else {
                        System.out.println("Nenhum pedido criado.");
                    }
                    break;
                case 5:
                    if (pedidoAtual != null && pedidoAtual.processado) {
                        pedidosSalvos.add(pedidoAtual);
                        System.out.println("Pedido salvo!");
                    } else {
                        System.out.println("Crie e processe um pedido antes de salvar.");
                    }
                    break;
                case 6:
                    System.out.println("Pedidos salvos:");
                    for (Pedido p : pedidosSalvos) {
                        System.out.println(p);
                    }
                    break;
                case 7:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        sc.close();
    }
}