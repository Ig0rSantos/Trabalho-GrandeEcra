package Menus;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static Funcoes.Funcoes01.lerUserPass;
import static Funcoes.Funcoes01.mostrarCopyright;
import static Menus.MenuAdmin.menuAdmin;
import static Menus.MenuCliente.menuCliente;

public class Menu {

    /**
     * Função que permite ver o menu inicial
     *
     * @throws FileNotFoundException Retorna o menu inicial com as opções de escolha para cliente e admin
     */
    public static void menuInicial() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n =========== GRANDEECRA ===========");
            System.out.println("\n Grandes histórias merecem um grande ecrã.");

            System.out.println("\n1.Admin");
            System.out.println("2.Cliente");
            System.out.println("0.Sair");

            System.out.println("==============================");

            System.out.print("\nOpção: ");
            opcao = input.nextInt();


            switch (opcao) {

                case 1:// Admin
                    System.out.print("Username: ");
                    String usernameInput = input.next();

                    System.out.print("Password: ");
                    String passwordInput = input.next();

                    if (lerUserPass("GrandeEcra/File/GrandeEcra_AdminLogin.csv", usernameInput, passwordInput)) {
                        menuAdmin();
                    } else {
                        System.out.println("Credenciais inválidas!");
                    }
                    break;

                case 2:// Cliente
                    menuCliente();
                    System.out.println("Cliente");

                    input.nextLine(); //Limpa o buffer
                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    mostrarCopyright(); // apresentação do copyright
                    break;

                default:
                    System.out.println("Opção Inválida!");
                    break;
            }

        } while (opcao != 0);
    }

    public static void main(String[] args) throws FileNotFoundException {

        menuInicial();
    }
}
