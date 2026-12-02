# Trabalho-GrandeEcra

🎬 Grande Ecrã - Sistema de Gestão Cinematográfica
📖 Descrição

O Grande Ecrã é uma aplicação desenvolvida em Java com o objetivo de simular a gestão de um cinema.

O sistema permite a utilização em dois perfis distintos:

Administrador
Cliente

A informação é armazenada em ficheiros CSV e TXT, sendo carregada para matrizes para posterior processamento.

🛠 Tecnologias Utilizadas
Java
CSV
TXT
Matrizes (String[][])
Scanner
File
PrintWriter
Random
📂 Estrutura do Projeto
Plain Text
GrandeEcra
│
├── File
│ ├── GrandeEcra_Bilhetes.csv
│ ├── GrandeEcra_Filmes.csv
│ ├── GrandeEcra_Quiz.csv
│ ├── GrandeEcra_Cartaz.txt
│ ├── GrandeEcra_Copyright.txt
│ ├── Sala_Mar.csv
│ ├── Sala_Terra.csv
│ └── Sala_Sol.csv
│
├── Funcoes
│ └── Funcoes01.java
│
├── Menus
│ ├── Menu.java
│ ├── MenuAdmin.java
│ └── MenuCliente.java
│
└── README.md

📋 Funcionalidades
👨‍💼 Área Administrador
1. Consultar Ficheiros

Permite visualizar o conteúdo dos ficheiros utilizados pela aplicação.

2. Estatísticas Gerais de Vendas

Apresenta:

Quantidade total de bilhetes vendidos
Receita total
Valor médio por bilhete
3. Receita por Sala

Calcula para cada sala:

Quantidade de bilhetes vendidos
Receita obtida

Salas disponíveis:

Mar
Terra
Sol
4. Receita por Filme

Permite pesquisar um filme específico e visualizar:

Número de bilhetes vendidos
Receita total obtida
5. Top 3 Filmes com Maior Receita

Apresenta:

Título do filme
Número de bilhetes vendidos
Receita total

Ordenados por:

Maior receita
Ordem decrescente
6. Resetar Lotação de Sala

Permite libertar todos os lugares de uma sala.

Apresenta:

Número de lugares libertados
Estado final da lotação


🎟 Área Cliente
1. Novo Registo

Permite inserir:

Nome
Contacto telefónico
E-mail

Apresentando posteriormente os dados introduzidos.

2. Consultar Cartaz Cinematográfico

Apresenta o conteúdo do ficheiro:

Plain Text
GrandeEcra_Cartaz.txt

preservando formatação, alinhamento e ASCII Art.

3. Pesquisar Filmes por Género

Permite pesquisar um género cinematográfico.

Apresenta:

Título
Realizador
Ano
Duração
Idade mínima
Classificação

A pesquisa ignora diferenças entre maiúsculas e minúsculas.

4. Visualizar Mapa de Sala

Apresenta:

Mapa da sala
Lugares livres
Lugares ocupados
Lotação total
Taxa de ocupação

Exemplo:

Plain Text
1 2 3 4 5 6 7 8
 
A O O X O O O O O
B O X O O O O O O
C O O O X O O O O
 
O - Disponível
X - Ocupado
5. Reservar Bilhetes

Permite:

Selecionar uma sala
Escolher quantidade de bilhetes
Selecionar lugares
Validar disponibilidade

Após confirmação:

Atualiza o ficheiro da sala
Guarda a reserva
Apresenta os lugares reservados
6. Recomendar Filmes

Sistema de recomendação baseado em:

Idade
Género favorito
Tempo disponível
Ano mínimo pretendido

Pontuação:

Critério	Pontos
Género correspondente	+30
Duração compatível	+20
Ano mínimo	+10
Classificação ≥ 8	+20
Classificação ≥ 9	+10

Filmes incompatíveis com a idade do cliente são excluídos.

7. Quiz Cinematográfico

Disponibiliza três modos de jogo:

Modalidade	Perguntas
Curta-Metragem	5
Longa-Metragem	10
Saga Completa	20

No final apresenta:

Respostas corretas
Respostas incorretas
Percentagem de sucesso
Classificação obtida

Classificações:

Percentagem	Resultado
0% - 24%	Só veio pelas pipocas
25% - 49%	Só vê ao domingo à tarde
50% - 74%	Cinéfilo de bancada
75% - 99%	Spielberg da freguesia
100%	Óscar de Ouro
💾 Gestão de Ficheiros

O projeto utiliza ficheiros CSV para:

Filmes
Bilhetes
Lotação das salas
Perguntas do Quiz

e ficheiros TXT para:

Cartaz cinematográfico
Créditos da aplicação

A leitura é efetuada para matrizes bidimensionais:

Java
String[][] matriz

permitindo posteriormente realizar pesquisas, cálculos e estatísticas.

🧠 Conceitos Aplicados

Durante o desenvolvimento foram utilizados:

Métodos
Matrizes
Arrays
Ciclos for
Ciclos while
Ciclos do while
Condições if / else
switch
Manipulação de ficheiros
Programação modular
Tratamento básico de validações
👨‍💻 Autor

[O Teu Nome]

Projeto desenvolvido no âmbito da formação de Programação Java.
