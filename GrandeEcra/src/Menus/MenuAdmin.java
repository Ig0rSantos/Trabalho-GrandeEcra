package Menus;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static Funcoes.Funcoes01.*;


public class MenuAdmin {
    public static void menuAdmin() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n =========== MENU ADMIN ===========");

            System.out.println("\n1. Consultar ficheiros");
            System.out.println("2. Estatisticas gerais de vendas");
            System.out.println("3. Receita por sala");
            System.out.println("4. Receita por filme");
            System.out.println("5. Top 3 filmes com maior receita");
            System.out.println("6. Resetar lotação de uma sala");
            System.out.print("0. \nvoltar: ");
            opcao = input.nextInt();


            switch (opcao) {

                case 1:
                    subMenuAdmin(); // consultar o sub menu do admim para ler os ficheiros

                    System.out.println("Consultar ficheiros");
                    input.nextLine(); //Limpa o buffer
                    break;

                case 2:
                    System.out.println("Estatisticas da venda de bilhjetes: ");
                    estatisticasDeVendas();
                    break;

                case 3:
                    System.out.println("Receita por sala foi de: ");
                    receitaPorSala();
                    break;

                case 4:
                    System.out.println("Receita por filme");
                    receitaPorFilme();
                    break;
                case 5:
                    // TODO: preciso criar função
                    System.out.println("Top 3 filmes com maior receita");
                    break;
                case 6:
                    System.out.println(" Resetar lotação de uma sala");
                    resetarLotacaoSala();
                    break;
            }

        } while (opcao != 0);
    }
    public static void main(String[] args) throws FileNotFoundException {

        // menu inicial que esta na pasta funcoes onde tem o menu do admin e opções
        menuInicial();

    }
}

