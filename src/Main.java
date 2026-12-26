/**
 Estoqye facil
 Diferente que o controle de gasto, não confunda a main com outra main!

 */


import java.util.Scanner;
import java.util.ArrayList;

public class Main{
    static Scanner teclado = new Scanner(System.in);
    static ArrayList<CadastroDeProdutos> produtos = new ArrayList<>();

    //Menus
    public static void Menus(){
        // Scanner teclado = new Scanner(System.in);
        int opcao;

        do{
            System.out.println("========================================");
            System.out.println("|        ESTOQUE FÁCIL                 |");
            System.out.println("|    Sistema de Controle de Estoque    |");
            System.out.println("========================================");

            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Consultar produto");
            System.out.println("4 - Atualizar produto");
            System.out.println("5 - Remover produto");
            System.out.println("6 - Registrar entrada de estoque");
            System.out.println("7 - Registrar saída de estoque");
            System.out.println("8 - Consultar estoque baixo");
            System.out.println("9 - Consultar produtos sem estoque");
            System.out.println("10 - Calcular valor total do estoque");
            System.out.println("0 - Sair do sistema");

            System.out.println("========================================");
            System.out.print("Escolha uma opção: ");
            opcao = teclado.nextInt();

            switch (opcao){
                case 1:
                    System.out.println("CADASTRANDO PRODUTOS");

                    cadastrarProduto();

                    break;

                case 2:
                    System.out.println("LISTANDO PRODUTOS: ");

                    listarProdutos();

                    break;

                case 3:
                    System.out.println("CONSULTANDO PRODUTOS");

                    consultarProduto();

                    break;

                case 4:
                    System.out.println("ATUALIZANDO O PRODUTOS");
                    break;

                case 5:
                    System.out.println("REMOVER PRODUTOS");
                    break;

                case 6:
                    //Registrar entrada de estoque
                    System.out.println("REGISTRAR ENTRADA DE ESTOQUE");
                    break;

                case 7:
                    //Registrar saída de estoque
                    System.out.println("REGISTRAR SAIDA DE ESTOQUE");
                    break;

                case 8:
                    //Consultar estoque baixo
                    System.out.println("CONSULTAR ESTOQUE BAIXO");
                    break;

                case 9:
                    //Consultar produtos sem estoque
                    System.out.println("CONSULTAR PRODUROS SEM ESTOQUE");
                    break;

                case 10:
                    //Calcular valor total do estoque
                    System.out.println("CALCULAR VALOR TORAL DO ESTOQUE");
                    break;

                case 0:
                    //Sair do Sistemas
                    System.out.println("SAIR DO SISTEMAS");
                    break;

                default:
                    System.out.println("Opção invalida...");
                    break;


            }
        }while(opcao != 0);
    }


    //Registro Cadastro produtos
    public record CadastroDeProdutos(int codigoProduto, String nome, String categoria, double precoCompra, double precoVenda, int quantidade, int estoqueMinimo) {


    }

    public static void cadastrarProduto() {
        //Scanner teclado = new Scanner(System.in);

        System.out.print("Código do produto: ");
        int codigo = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Nome do produto: ");
        String nome = teclado.nextLine();

        System.out.print("Categoria: ");
        String categoria = teclado.nextLine();

        System.out.print("Preço de Compra: R$");
        double precoCompra = teclado.nextDouble();

        System.out.print("Preço de Venda: R$");
        double precoVenda = teclado.nextDouble();

        System.out.print("Quantidade do Produtos: ");
        int quantidade = teclado.nextInt();

        System.out.print("Estoque minima: ");
        int estoqueMinimo = teclado.nextInt();

        CadastroDeProdutos produto = new CadastroDeProdutos(
                codigo, nome, categoria, precoCompra, precoVenda, quantidade, estoqueMinimo
        );

        // Armazenar o produto na lista
        produtos.add(produto);
        System.out.println("Produto cadastrado: " + produto);
    }

    public static void listarProdutos(){
        for(CadastroDeProdutos produto : produtos) {
            if (produto.codigoProduto() > 0) {
                System.out.println("========================================");

                System.out.println("Código: " + produto.codigoProduto());
                System.out.println("Produtos: " + produto.nome());
                System.out.println("Tipo de categoria: " + produto.categoria());
                System.out.println("Preço de compra: R$" + produto.precoCompra());
                System.out.println("Preço de venda: R$" + produto.precoVenda());
                System.out.println("Quantidade de Estoque: " + produto.quantidade());
                System.out.println("Quantidade de estoque minima: " + produto.estoqueMinimo());

                System.out.println("========================================");
            }
        }

    }

    public static void consultarProduto() {

    }

    //Função Principal
    public static void main(String[] args) {

        Menus();

        System.out.println("Hello World!");
    }
}