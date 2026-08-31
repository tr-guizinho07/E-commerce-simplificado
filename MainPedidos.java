import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainPedidos {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        boolean continuar = true;
        double valorTotal = 0;
        ClassePedido pedidos = null;
        ClasseProduto produtoCadastrado = null;
        while (continuar) {
            System.out.println("\n-------------------\n");
            System.out.println("[1] Cadastrar Produto");
            System.out.println("[2] Criar pedido");
            System.out.println("[3] Adicionar Produto ao pedido");
            System.out.println("[4] Aplicar cupom");
            System.out.println("[5] Ver valor total");
            System.out.println("[6] sair");
            char opcao = leitor.next().charAt(0);
            leitor.nextLine();
            switch (opcao) {
                case '1':
                    System.out.print("Nome do produto: ");
                    String nome = leitor.nextLine();
                    System.out.print("Digite o codigo SKU");
                    String codigoSKU = leitor.nextLine();
                    System.out.print("Preco: ");
                    double preco = leitor.nextDouble();
                    System.out.print("Quantidade em estoque: ");
                    int qntEstoque = leitor.nextInt();
                    System.out.print("Seu produto e [Fisico/Digital/Assinatura] ");
                    String tipoProduto = leitor.next();
                    leitor.nextLine();
                    if(tipoProduto.equalsIgnoreCase("Fisico")){
                        System.out.print("Digite o peso do produto ");
                        double peso = leitor.nextDouble();
                        produtoCadastrado = new ClasseProdutoFisico(nome, codigoSKU, preco, qntEstoque, peso);
                    }else if(tipoProduto.equalsIgnoreCase("Digital")){
                        System.out.print("Tamanho em MB: ");
                        double tamanhoMB = leitor.nextDouble();
                        produtoCadastrado = new ClasseProdutoDigital(nome, codigoSKU, preco, qntEstoque, tamanhoMB);
                    }else if(tipoProduto.equalsIgnoreCase("Assinatura")){
                        System.out.print("Qual e a periodicidade: ");
                        int periodicidade = leitor.nextInt();
                        produtoCadastrado = new ClasseProdutoAssinatura(nome, codigoSKU, preco, qntEstoque, periodicidade);
                    }else{
                        System.out.println("\n-------------------\n");
                        System.out.println("Tipo de produto invalido!!!");
                        System.out.println("\n-------------------\n");
                    }
                break;
                case '2':
                        pedidos = new ClassePedido();
                        System.out.println("\n-------------------\n");
                        System.out.println("Pedido criado com sucesso");
                        System.out.println("\n-------------------\n");
                break;
                case '3':
                    if(produtoCadastrado != null && pedidos != null){
                        System.out.print("Quantidade desejada: ");
                        int qntDesejada = leitor.nextInt();
                        pedidos.adicionarProduto(produtoCadastrado, qntDesejada);
                        System.out.println("\n-------------------\n");
                        System.out.println("Produto adicionado com sucesso");
                        System.out.println("\n-------------------\n");
                    }else{
                        System.out.println("\n-------------------\n");
                        System.out.println("Produto invalido!!!");
                        System.out.println("\n-------------------\n");
                    }
                break;
                case '4':
                    if(pedidos != null){
                        System.out.print("Digite o codigo: ");
                        String codigo = leitor.nextLine();
                        valorTotal = pedidos.aplicarCupom(codigo);
                        System.out.println("\n-------------------\n");
                        System.out.println("Produto adicionado com sucesso");
                        System.out.println("\n-------------------\n");
                    }else{
                        System.out.println("\n-------------------\n");
                        System.out.println("Erro!!!");
                        System.out.println("\n-------------------\n");
                    }
                break;
                case '5':
                    if(pedidos != null){
                        valorTotal = pedidos.calcularTotal();
                        System.out.println("\n-------------------\n");
                        System.out.printf("Valor total e de %.2f R$\n ", valorTotal);
                        System.out.println("\n-------------------\n");
                    }else{
                        System.out.println("\n-------------------\n");
                        System.out.println("Erro!!!");
                        System.out.println("\n-------------------\n");
                    }
                break;
                case '6':
                    continuar = false;
                break;
                default:
                    System.out.println("\n-------------------\n");
                    System.out.println("Opcao invalido!!!");
                    System.out.println("\n-------------------\n");
                break;
            }
        }
    }
}
