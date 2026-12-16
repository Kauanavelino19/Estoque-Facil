/**
    Esse é um programa para mim treina antes de ir para o java, eu passei a disciplina introdução aos algoritmo
    @author Kauan Felipe
    @version 1
    @since 2026-12-15
 */




import java.util.Scanner;
public class ControleDeGasto {
    public static void menus(){
        int opcao;
        double valorReceita = 0, valorFinal = 0, aux,valorDespesa;
        Scanner scanner = new Scanner(System.in);

        do{
            System.out.println("================================");
            System.out.println("      CONTROLE DE GASTOS      ");
            System.out.println("================================");

            System.out.println(" 1 - Registrar receita ");
            System.out.println(" 2 - Registrar despesa ");
            System.out.println(" 3 - Consultar saldo ");
            System.out.println(" 4 - Ver histórico ");
            System.out.println(" 0 - Encerrar programa ");

            System.out.print("Escolhe uma opção: ");
            opcao = scanner.nextInt();



            switch (opcao) {
                case 1:
                    System.out.print(" Digite um valor: ");
                    valorReceita = scanner.nextDouble();

                    if(valorReceita > 0){
                        aux = valorReceita;
                        valorReceita = valorFinal;
                        valorFinal = valorReceita + aux;
                    }
                    break;
                case 2:
                    System.out.print("Digite o valor da despesa: ");
                    valorDespesa = scanner.nextDouble();

                    if(valorDespesa > 0) {
                        aux = valorDespesa;
                        valorDespesa = valorFinal;
                        valorFinal = valorDespesa - aux;
                        System.out.println("Despesa registrada!");
                    }
                    break;
                case 3:
                    System.out.println(" Consultando o  saldo... ");
                    System.out.println("R$ " + valorFinal);
                    break;
                case 4:
                    System.out.println(" Vendo o  histórico... ");
                    break;
                case 0:
                    System.out.println(" Encerrou o  programa... ");
                    break;

                default:
                    System.out.println("Nenhum opção valida....");
                    break;
            }
        }while(opcao != 0);



    }
    public static void main(String[] args) {
        menus();
    }
}
