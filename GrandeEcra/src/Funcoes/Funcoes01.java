package Funcoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import static Menus.MenuAdmin.menuAdmin;
import static Menus.MenuCliente.menuCliente;

public class Funcoes01 {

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

            System.out.println("\n1.Cliente");
            System.out.println("2.Admin");
            System.out.println("0.Sair");

            System.out.print("\nOpção: ");
            opcao = input.nextInt();


            switch (opcao) {

                case 1:// Cliente
                    menuCliente();
                    System.out.println("Cliente");
                    input.nextLine(); //Limpa o buffer
                    break;

                case 2:// Admin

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
        return false;
    }


    /**
     * lFunção que lê os ficheiros da pasta "File"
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
     * Função que lê o número de linhas de um ficheiro
     *
     * @param caminho Conteúdo que queremos ler
     * @return número de linhas de um ficheiro txt
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static int contarNumeroLinhas(String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroLinhas = 0;

        while (sc.hasNextLine()) {
            numeroLinhas++;
            sc.nextLine();
        }
        return numeroLinhas;
    }


    /**
     * Função que lê o número de linhas de um ficheiro
     *
     * @param caminho   Conteúdo que queremos ler
     * @param separador
     * @return número de linhas de um ficheiro txt
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static int contarNumeroColunas(String caminho, String separador) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        String primeiraLinha = sc.nextLine();

        String[] linhaSeparada = primeiraLinha.split(separador);

        return linhaSeparada.length;
    }

    // -+-+-+-+-+-+-+-++- EXCLUIR CABEÇALHO PARA A MATRIZ -+-+-+-+-+-+-+-++-

    /**
     * Função que lê o conteudo de um ficheiro para uma matriz, excluindo o cabeçalho
     *
     * @param caminho caminho para o ficheiro
     * @return matriz string com o conteudo do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static String[][] lerFicheiroParaMatrizSemCabecalho(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhasFicheiro = contarNumeroLinhas(caminho);
        int numeroColunasFicheiro = contarNumeroColunas(caminho, separador);

        String[][] matriz = new String[numeroLinhasFicheiro - 1][numeroColunasFicheiro];

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        sc.nextLine(); // avançar sem o cabeçalho

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {

            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int linha = 0; linha < linhaSeparada.length; linha++) {
                matriz[linhaPreencher][linha] = linhaSeparada[linha];
            }
            linhaPreencher++;
        }
        return matriz;
    }
// -+-+-+-+-+-+-+-++- INCLUIR CABEÇALHO PARA A MATRIZ -+-+-+-+-+-+-+-++-

    /**
     * Função que lê o conteudo de um ficheiro para uma matriz, Incluindo o cabeçalho
     *
     * @param caminho caminho para o ficheiro
     * @return matriz string com o conteudo do ficheiro
     * @throws FileNotFoundException caso o ficheiro não seja encontrado
     */
    public static String[][] lerFicheiroParaMatrizIncluindoCabecalho(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhasFicheiro = contarNumeroLinhas(caminho);
        int numeroColunasFicheiro = contarNumeroColunas(caminho, separador);

        String[][] matriz = new String[numeroLinhasFicheiro][numeroColunasFicheiro];

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        //sc.nextLine(); // excluí o cabeçalho de um ficheiro

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {

            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int coluna = 0; coluna < linhaSeparada.length; coluna++) {
                matriz[linhaPreencher][coluna] = linhaSeparada[coluna];
            }
            linhaPreencher++;
        }
        return matriz;
    }

// -+-+-+-+-+-+-+-++-+-+-+ 1. Consultar ficheiros +-+-+-+-+-+-+-+-+-+

    /**
     * Função que apresenta o subMenu do admin
     *
     * @throws FileNotFoundException Retorna o subMenu do adnib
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
                    consultarFicheiros("GrandeEcra/File/GrandeEcra_AdminLogin.csv");
                    //input.nextLine(); //Limpa o buffer
                    break;
                case 2:
                    consultarFicheiros("GrandeEcra/File/GrandeEcra_Bilhetes.csv");
                    break;
                case 3:
                    consultarFicheiros("GrandeEcra/File/GrandeEcra_Cartaz.txt");
                    break;
                case 4:
                    consultarFicheiros("GrandeEcra/File/GrandeEcra_Copyright.txt");
                    break;
                case 5:
                    consultarFicheiros("GrandeEcra/File/GrandeEcra_Filmes.csv");
                    break;
                case 6:
                    consultarFicheiros("GrandeEcra/File/GrandeEcra_Quiz.csv");
                    break;
                case 7:
                    consultarFicheiros("GrandeEcra/File/Sala_Mar.csv");
                    break;
                case 8:
                    consultarFicheiros("GrandeEcra/File/Sala_Sol.csv");
                    break;
                case 9:
                    consultarFicheiros("GrandeEcra/File/Sala_Terra.csv");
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

    // +-+-+-+-+-+-++-+-+-++-+-+-+ 2. Estatísticas gerais de vendas+-+-+-+-+-++-+-+

    /**
     * Função para calcular o valor total dos bilhetes
     *
     * @param matriz
     * @return valor total de todos os bilhetes
     * @throws FileNotFoundException
     */
    public static double receitaDasVendas(String[][] matriz) {

        double totalVendido = 0;

        // TODO:linha =1 para ignorar o cabeçalho no ficheiro
        for (int linha = 0; linha < matriz.length; linha++) {
            totalVendido += Double.parseDouble(matriz[linha][10]);
        }

        return totalVendido;

    }

    /**
     * Função que l~e a matriz e devolve o numero de bilhetes vendidos
     *
     * @param matriz
     * @return total de bilhetes vendidos
     */
    public static int bilhetesVendidos(String[][] matriz) {

        // saber quantas linhas existe retorna os numero de bilhetes
        return matriz.length;
    }

    /**
     * Função que lê o valor médio dos bilhetes
     *
     * @return o valor medio dos bilhetes
     * @throws FileNotFoundException
     */
    public static double valorMedio(String[][] matriz) {

        // bilhetes que estão na matriz
        int totalBilhetes = bilhetesVendidos(matriz);

        // evita a divisão por zero bilhetes!
        if (totalBilhetes == 0) {
            return 0;
        }
        // valor médio = receita total / número de bilhetes
        double totalReceita = receitaDasVendas(matriz);

        return totalReceita / totalBilhetes;
    }

    // -+-+-+-+-+-++-+-estatísticas de vendas agregando todas as funções anteriores +-+-+-+-+-+-+-+-+

    /**
     * Função que apresenta as estatísticas de vendas agregando todas anteriores
     */
    public static void estatisticasDeVendas() throws FileNotFoundException {

        String[][] matriz = lerFicheiroParaMatrizSemCabecalho("GrandeEcra/File/GrandeEcra_Bilhetes.csv", ";");

        int totalBilhetes = bilhetesVendidos(matriz);

        double receitaTotal = receitaDasVendas(matriz);

        double valorMedioBilhete = valorMedio(matriz);

        // duas casas decimais apenas
        System.out.println("Total de bilhetes vendidos: " + totalBilhetes);

        System.out.println("Receita total: " + receitaTotal + "EUR");

        System.out.println("Valor médio por bilhete: " + valorMedioBilhete + "EUR");
    }

    // +-+-+-+-+-+-+-+-+ 3. Receita por sala +-+-+-+-+-+-+-

    /**
     * Função que calcula o valor de cada sala
     *
     * @throws FileNotFoundException Retorna os bilhetes vendidos e o valor total da sala
     */
    public static void receitaPorSala() throws FileNotFoundException {

        String[][] matriz = lerFicheiroParaMatrizSemCabecalho("GrandeEcra/File/GrandeEcra_Bilhetes.csv", ";");

        int bilhetesMar = 0;
        int bilhetesSol = 0;
        int bilhetesTerra = 0;

        double receitaMar = 0;
        double receitaSol = 0;
        double receitaTerra = 0;

        for (int linha = 0; linha < matriz.length; linha++) {

            if (matriz[linha][6].equals("Mar")) {

                bilhetesMar++;

                receitaMar += Double.parseDouble(matriz[linha][10]);
            }

            if (matriz[linha][6].equals("Sol")) {

                bilhetesSol++;

                receitaSol += Double.parseDouble(matriz[linha][10]);
            }

            if (matriz[linha][6].equals("Terra")) {

                bilhetesTerra++;

                receitaTerra += Double.parseDouble(matriz[linha][10]);
            }
        }

        System.out.println("Na Sala Mar");
        System.out.println("Quantidade de bilhetes vendidos: " + bilhetesMar);
        System.out.printf("Valor total: " + receitaMar + "EUR");

        System.out.println("Na Sala Sol");
        System.out.println("Quantidade de bilhetes vendidos: " + bilhetesSol);
        System.out.printf("Valor total: " + receitaSol + "EUR");

        System.out.println("Na Sala Terra");
        System.out.println("Quantidade de bilhetes vendidos: " + bilhetesTerra);
        System.out.println("Valor total: " + receitaTerra + "EUR");
    }


    // +-+-+-+-+-+-+-+-+ 4. Receita por filme +-+-+-+-+-+-+-

    /**
     * Função que calcula a receita de um filme
     *
     * @throws FileNotFoundException Retorna o número de bilhetes vendidos e a receita total de um filme
     */
    public static void receitaPorFilme() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        // ler ficheiro para a matriz
        String[][] matriz = lerFicheiroParaMatrizSemCabecalho("GrandeEcra/File/GrandeEcra_Bilhetes.csv", ";");

        System.out.print("Qual o nome do filme a pesquisar: ");
        String filme = input.nextLine();

        int bilhetesVendidos = 0;
        double receitaTotal = 0;

        for (int linha = 0; linha < matriz.length; linha++) {

            if (matriz[linha][5].equals(filme)) {

                bilhetesVendidos++;

                receitaTotal += Double.parseDouble(matriz[linha][10]);
            }
        }

        // se não houver bilhetes vendidos
        if (bilhetesVendidos == 0) {

            System.out.println("Não há bilhetes para o filme: " + filme);

        } else {

            System.out.println("Nome do filme: " + filme);
            System.out.println(" Quantidade de bilhetes vendidos: " + bilhetesVendidos);
            System.out.println("Valor total de bilhetes vendidos: " + receitaTotal + " EUR");
        }
    }


    //-+-+-+-+-++-+-+-++-+-+-+ 5. Top 3 filmes com maior receita  +-+-+-++-+-+-+-+-+-
    // TODO:
    //      Calcular a receita total de cada filme e apresentar os três filmes com maior faturação, por ordem decrescente. Para cada
    // TODO:
    //      filme, imprimir o título, número de bilhetes vendidos e receita total. Em caso de empate, ordenar pelo título (ordem
    //TODO:
    //      alfabética). Se existirem menos de três filmes com vendas, apresentar apenas os existentes.


    // +-+-+-+-+-+-+-+-+-+--++-+- 6. Resetar lotação de uma sala -+-+-+-+--+-+-+-+-

    /**
     * Função que escreve uma matriz para um ficheiro CSV
     *
     * @param caminho caminho do ficheiro
     * @param matriz  matriz a guardar
     * @throws FileNotFoundException
     */
    public static void escreverMatrizFicheiro(String[][] matriz, String caminho) throws FileNotFoundException {

        File ficheiro = new File(caminho);

        PrintWriter pw = new PrintWriter(ficheiro);

        for (int linha = 0; linha < matriz.length; linha++) {

            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {

                pw.print(matriz[linha][coluna]);

                if (coluna < matriz[linha].length - 1) {

                    pw.print(";");
                }
            }
            pw.println();
        }
        pw.close();
    }


    /**
     * Função que repõe a lotação de uma sala
     *
     * @throws FileNotFoundException
     */
    public static void resetarLotacaoSala() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        System.out.println("Escolha entre as salas: Mar | Terra | Sol");
        System.out.print("Nome da sala que pretende resetar: ");
        String nomeSala = input.nextLine();

        System.out.print("Deseja continuar? (S/N): ");
        String validarOpcao = input.nextLine();

        // Se a opção for diferente de S a operação é cancelada
        if (!validarOpcao.equalsIgnoreCase("S")) {

            System.out.println("Operação cancelada.");

            return;
        }

        // Ler a matriz da sala escolhida
        String[][] matriz = lerFicheiroParaMatrizIncluindoCabecalho("GrandeEcra/File/Sala_" + nomeSala + ".csv", ";");

        // 0 = lugares livres
        // 1= lugares ocupados

        int lugaresLibertados = 0;

        // Libertar todos os lugares
        for (int linha = 0; linha < matriz.length; linha++) {

            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {

                if (!matriz[linha][coluna].equals("0")) { // se valor na matriz for diferente de 0 conta como lugar livre

                    lugaresLibertados++;

                    matriz[linha][coluna] = "0";
                }
            }
        }

        // Guardar a nova matriz no ficheiro invocando a função anterior
        escreverMatrizFicheiro(matriz, "GrandeEcra/File/Sala_" + nomeSala + ".csv");

        // Calcular lugares totais da sala
        int totalLugares = matriz.length * matriz[0].length;

        System.out.println(lugaresLibertados + " lugares libertados.");
        System.out.println("Na sala " + nomeSala + ": tem " + totalLugares + " lugares disponíveis de " + totalLugares+".");
        System.out.println("Reposição de lugares feita com sucesso!");
    }


// ______________________________ AREA CLIENTE ___________________________


// -+-+-+-+-+-+-+-+-+ 1. Novo registo +-+-+-+-+-+-+--+-+-+
    // ver exercicios da FP01
    /**
     * Função que permite registar um novo cliente
     */
    public static void registoNovoCliente() {

        Scanner input = new Scanner(System.in);

        String nome;
        String telefone;
        String email;

        System.out.print("Escreva o Nome do cliente: ");
        nome = input.nextLine();

        System.out.print("Escreva contacto telefónico do cliente: ");
        telefone = input.nextLine();

        System.out.print("Escreva o email do cliente: ");
        email = input.nextLine();

        System.out.println("Novo cliente registado corretamente!");

        System.out.println("Nome: " + nome);
        System.out.println("Contacto telefónico: " + telefone);
        System.out.println("Email: " + email);
    }


    // -+-+-+-+-+--+-+-+-+-+--+ 2. Consultar cartaz cinematográfico -+-+-+-+-+-+-+-+---+-+
    // TODO: reutilizar a função "consultarFicheiros

    /**
     * Função que apresenta o cartaz cinematográfico
     *
     * @throws FileNotFoundException
     */
    public static void consultarCartazCine() throws FileNotFoundException {

        consultarFicheiros("GrandeEcra/File/GrandeEcra_Cartaz.txt");
    }

    // +-+-+-+-++-+-+-+-+-+-+-+ 3. Pesquisar filmes +--+-+-+--+-+-+--+-+-+-
    // TODO: utilizar a função receitaPorFilme
    /*public static void pesquisarMusicasGenero(String[][] matriz, String genero) {

        System.out.println("Músicas de " + genero);

        for (int linha = 0; linha < matriz.length; linha++) {

            if (matriz[linha][2].equals(genero)) {
                System.out.println(matriz[linha][1] + " | " + matriz[linha][0]);
            }

        }*/

    /**
     * Função que pesquisa filmes por género
     *
     * @throws FileNotFoundException
     */
    public static void pesquisarFilmesGenero() throws FileNotFoundException {

        Scanner input = new Scanner(System.in); // apresenta na consola
        //ler ficheiro para a matriz
        String [][] matriz = lerFicheiroParaMatrizSemCabecalho("GrandeEcra/File/GrandeEcra_Filmes.csv", ";");

        System.out.print("Qual o nome do genero a pesquisar: ");
        String genero = input.nextLine();

        // assumior que não há filme, por isso a false
        boolean encontrouFilmes = false;

        //print na consola

        System.out.println(" \nFilmes do género " + genero);

        for (int linha = 0; linha < matriz.length; linha++) {

            if (matriz[linha][2].equalsIgnoreCase(genero)) {

                encontrouFilmes = true;

                // imprimir dados do filme
                System.out.println("--+-+-+-+-+-+-+-");

                System.out.println("Título: " + matriz[linha][1]);
                System.out.println("Realizador: " + matriz[linha][3]);
                System.out.println("Ano: " + matriz[linha][4]);
                System.out.println("Duração: " + matriz[linha][5]);
                System.out.println("Idade mínima: " + matriz[linha][6]);
                System.out.println("Classificação: " + matriz[linha][7]);
            }
        }

        if (!encontrouFilmes) { // se no ciclo não encontrar filmes

            System.out.println("Não foram encontrados filmes para o género " + genero);
        }
    }

    // +-+-+-+-+-+-+-+-+-+-+- 4. Visualizar mapa de uma sala +-+-+-+-+-+-+

    



    }



