package Funcoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Funcoes01 {

    /**
     * Função que permite ver o menu inicial
     *
     * @throws FileNotFoundException
     */
    public static void menuInicial() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n =========== GRANDEECRA ===========");
            System.out.println("\n Grandes histórias merecem um grande ecrã.");

            System.out.println("\n1.Cliente");
            System.out.println("2.Admin");
            System.out.println("0.Sair");

            System.out.print("\nOpção: ");
            opcao = input.nextInt();


            switch (opcao) {


                case 1:// Cliente
                    menuCliente();
                    System.out.println("Admin");
                    input.nextLine(); //Limpa o buffer
                    break;

                case 2:// Admin

                    System.out.print("Username: ");
                    String usernameInput = input.next();

                    System.out.print("Password: ");
                    String passwordInput = input.next();

                    if (lerUserPass("File/GrandeEcra_AdminLogin.csv", usernameInput, passwordInput)) {
                        menuAdmin();
                    } else {
                        System.out.println("Credenciais inválidas!");
                    }

                case 0:
                    System.out.println("Sair");
                    break;

                default:
                    System.out.println("Opção Inválida!");
                    break;
            }

        } while (opcao != 0);
    }


    /**
     * lê o username e a password de um ficheiro csv
     *
     * @param username
     * @param password
     * @return
     * @throws FileNotFoundException
     */
    public static boolean lerUserPass(String file, String username, String password) throws FileNotFoundException {

        File ficheiro = new File(file);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {

            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(";");

            if (username.equals(linhaSeparada[0]) && password.equals(linhaSeparada[1])) {
                return true;
            }
        }
        return false; // TODO: alterado para false
    }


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
                    //estatisticaDeVendas(); // ler as estatisticas
                   // String totalVendido;
                    //System.out.println("Total de bilhetes vendidos: " + totalVendido);
                  //  System.out.println("Receita total: " + receitaTotalBilhetes);
                 //   System.out.println("valor médio por bilhete" + valorMedioBilhete);

                    break;

                case 3:
                    System.out.println("Receita por sala");
                    break;

                case 4:
                    System.out.println("Receita por sala");
                    break;

                case 5:
                    System.out.println("Receita por sala");
                    break;

                case 6:
                    System.out.println("Receita por sala");
                    break;

            }

        } while (opcao != 0);
    }

    /**
     * lFunção que ê os ficheiros da pasta "File"
     *
     * @param caminho
     * @throws FileNotFoundException
     */
    public static void consultarFicheiros(String caminho) throws FileNotFoundException {

        File file = new File(caminho);
        Scanner sc = new Scanner(file);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
    }

    /**
     * Função que apresenta o subMenu do admin
     *
     * @throws FileNotFoundException
     * Retorna o subMenu do adnib
     */ 
    public static void subMenuAdmin() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n =========== SUB MENU  ===========");

            System.out.println("\n1. GrandeEcra_AdminLogin.csv");
            System.out.println("2. GrandeEcra_Bilhetes.csv");
            System.out.println("3. GrandeEcra_Cartaz.txt");
            System.out.println("4. GrandeEcra_Copyright.txt");
            System.out.println("5. GrandeEcra_Filmes.csv");
            System.out.println("6. GrandeEcra_Quiz.csv");
            System.out.println("7. Sala_Mar.csv");
            System.out.println("8. Sala_Mar.csv");
            System.out.println("9. Sala_Terra.csv");
            System.out.print("0. voltar: ");
            opcao = input.nextInt();


            switch (opcao) {

                case 1:
                    consultarFicheiros("File/GrandeEcra_AdminLogin.csv");
                    //input.nextLine(); //Limpa o buffer
                    break;

                case 2:
                    consultarFicheiros("File/GrandeEcra_Bilhetes.csv");
                    break;

                case 3:
                    consultarFicheiros("File/GrandeEcra_Cartaz.txt");
                    break;

                case 4:
                    consultarFicheiros("File/GrandeEcra_Copyright.txt");
                    break;

                case 5:
                    consultarFicheiros("File/GrandeEcra_Filmes.csv");
                    break;

                case 6:
                    consultarFicheiros("File/GrandeEcra_Quiz.csv");
                    break;

                case 7:
                    consultarFicheiros("File/Sala_Mar.csv");
                    break;

                case 8:
                    consultarFicheiros("File/Sala_Sol.csv");
                    break;

                case 9:
                    consultarFicheiros("File/Sala_Terra.csv");
                    break;

                case 0:
                    System.out.println("Voltar");
                    break;

                default:
                    System.out.println("Opção Inválida!");
                    break;
            }

        } while (opcao != 0);
    }
    //---------------------------------BILHETES----------------------------

    /**
     * Função que calcula valores dos bilhetes
     *
     * @return total de bilhetes vendidos, receita total e o valor médio por bilhete
     * @throws FileNotFoundException
     */
    public static double estatisticaDeVendas(String[][] matriz) throws FileNotFoundException {

        double totalVendido = 0;


        for (int linha = 0; linha < matriz.length; linha++) {
            totalVendido += Double.parseDouble(matriz[linha][10]);
        }

        return totalVendido;
        
    }

    /**
     * F
     * @param matriz
     * @return
     * @throws FileNotFoundException
     */
    public static double valorMedio(String[][] matriz) throws FileNotFoundException {

        String[][] matriz1 = matriz;
        estatisticaDeVendas(String[][]matriz1) //invocar a função acima!!
        double valorMedio = 0;


        for (int linha = 0; linha < matriz1.length; linha++) {
            
         
        }

        return valorMedio;

    }


// valor medio é o retorno de estatiscas de venda a dividir pelo nr de bilhetes

    // utilizar a mesma função para todas as outros files!



    // ______________________________ AREA CLIENTE ___________________________

    /**
     *
     */
    public static void menuCliente() {

        Scanner input = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n =========== MENU CLIENTE ===========");

            System.out.println("\n1. Novo registo");
            System.out.println("2. Consultar cartaz cinematografico");
            System.out.println("3.  Pesquisar filmes");
            System.out.println("4. Visualizar mapa de uma sala ");
            System.out.println("5.  Reservar bilhetes");
            System.out.println("6. Recomendar filmes");
            System.out.println("7. Quiz cinematografico");
            System.out.print("0. \nvoltar: ");
            opcao = input.nextInt();


            switch (opcao) {

                case 1:
                    System.out.println("Novo registo");
                    input.nextLine(); //Limpa o buffer
                    break;

                case 2:
                    System.out.println("Consultar cartaz cinematografico");
                    break;

                case 3:
                    System.out.println("Pesquisar filmes");
                    break;

                case 4:
                    System.out.println(" Visualizar mapa de uma sala ");
                    break;

                case 5:
                    System.out.println(" Reservar bilhetes ");
                    break;

                case 6:
                    System.out.println(" Recomendar filmes ");
                    break;

                case 7:
                    System.out.println(" Quiz cinematografico");
                    break;

                case 0:
                    System.out.println("Voltar");
                    break;

                default:
                    System.out.println("Opção Inválida!");
                    break;
            }

        } while (opcao != 0);
    }

    /**
     * Função que l~e o ficheiro da pasta File
     *
     * @param caminho
     * @throws FileNotFoundException
     */

}


