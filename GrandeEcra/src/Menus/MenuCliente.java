package Menus;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static Funcoes.Funcoes01.*;

public class MenuCliente {


    public static void menuCliente () throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n =========== MENU CLIENTE ===========");

            System.out.println("\n1. Novo registo");
            System.out.println("2. Consultar cartaz cinematografico");
            System.out.println("3. Pesquisar filmes");
            System.out.println("4. Visualizar mapa de uma sala ");
            System.out.println("5. Reservar bilhetes");
            System.out.println("6. Recomendar filmes");
            System.out.println("7. Quiz cinematografico");
            System.out.print("0. Seleciona 0 para voltar: ");
            opcao = input.nextInt();


            switch (opcao) {

                case 1:
                    registoNovoCliente();
                    System.out.println("\n Mais um cliente!");
                    input.nextLine(); //Limpa o buffer
                    break;

                case 2:
                    consultarCartazCine();
                    System.out.println("\n Este foi o cartaz cinematografico");
                    break;

                case 3:
                    pesquisarFilmesGenero();
                    System.out.println("\n Foram estes os filmes encontrados!");
                    break;

                case 4:
                    visualizarMapaSala();

                    System.out.println(" \n Este é o mapa da sala ");
                    break;

                case 5:
                    // TODO: reservarBilhetes()
                    System.out.println("\n ** EM CONTRUÇÃO **!");
                    break;

                case 6:
                    recomendarFilmes();
                    System.out.println("\n Escolha um dos três!!");
                    break;

                case 7:
                    System.out.println(" Quiz cinematografico");
                    quizCinema();
                    break;

                case 0:
                    System.out.println("Seleciona 0 para voltar");
                    break;

                default:
                    System.out.println("Opção Inválida!");
                    break;
            }

        } while (opcao != 0);
    }

    public static void main(String[] args) throws FileNotFoundException {

        // menu inicial que esta na pasta funcoes onde tem o menu do admin e opções
        menuInicial();
        //mostrarCopyright();
    }
}
