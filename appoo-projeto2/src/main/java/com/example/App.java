package com.example;

import java.util.Scanner;

public class App 
{
    private static final CrudDAO produtoDAO = new ProdutoDAO();
    private static final CrudDAO categoriaDAO = new CategoriaDAO();
    private static final CrudDAO marcaDAO = new MarcaDAO();

    public static void main( String[] args )
    {
        ConexaoBD.criarTabelas();
        Scanner scanner = new Scanner(System.in);
        
        int opcao = -1; 

        while (opcao != 0) {
            limparConsole();

            System.out.println("\nEscolha uma opção no menu:");
            System.out.println("1 Cadastrar");
            System.out.println("2 Excluir por ID");
            System.out.println("3 Exibir dados por ID");
            System.out.println("4 Alterar dados");
            System.out.println("5 Exibir todos");
            System.out.println("0 Sair");

            try {
                opcao = lerInteiro(scanner);
            } catch (NumberFormatException e) {
                opcao = -1; 
            }

            String resultadoOperacao = "";

            switch (opcao) {
                case 1:
                    limparConsole(); 
                    resultadoOperacao = handleCadastro(scanner);
                    limparConsole(); 
                    System.out.println(resultadoOperacao); 
                    pressionarEnterParaContinuar(scanner); 
                    break;
                case 2:
                    limparConsole(); 
                    resultadoOperacao = handleExcluir(scanner);
                    limparConsole();
                    System.out.println(resultadoOperacao);
                    pressionarEnterParaContinuar(scanner); 
                    break;
                case 3:
                    limparConsole(); 
                    resultadoOperacao = handleExibirPorId(scanner);
                    limparConsole();
                    System.out.println(resultadoOperacao);
                    pressionarEnterParaContinuar(scanner); 
                    break;
                case 4:
                    limparConsole(); 
                    resultadoOperacao = handleAlterar(scanner);
                    limparConsole();
                    System.out.println(resultadoOperacao);
                    pressionarEnterParaContinuar(scanner); 
                    break;
                case 5:
                    limparConsole(); 
                    resultadoOperacao = handleExibirTodos(scanner);
                    limparConsole();
                    System.out.println(resultadoOperacao);
                    pressionarEnterParaContinuar(scanner); 
                    break;
                case 0:
                    limparConsole(); 
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    limparConsole();
                    System.out.println("Opção inválida. Tente novamente.");
                    pressionarEnterParaContinuar(scanner); 
                    break;
            }
        }
        
        scanner.close();
        System.out.println("Programa finalizado.");
    }

    private static void limparConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void pressionarEnterParaContinuar(Scanner scanner) {
        System.out.println("\nPressione Enter para voltar ao menu...");
        scanner.nextLine();
    }

    private static int lerInteiro(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            return -1;
        }
    }

    private static String handleCadastro(Scanner scanner) {
        System.out.println("\n--- Cadastro ---");
        System.out.println("O que deseja cadastrar?");
        System.out.println("1 - Produto");
        System.out.println("2 - Categoria");
        System.out.println("3 - Marca");
        System.out.println("0 - Voltar ao menu principal");

        int tipo = lerInteiro(scanner);
        String nome;

        switch (tipo) {
            case 1:
                System.out.println("Digite o nome do Produto:");
                nome = scanner.nextLine();
                return produtoDAO.cadastrar(nome); 
            case 2:
                System.out.println("Digite o nome da Categoria:");
                nome = scanner.nextLine();
                return categoriaDAO.cadastrar(nome); 
            case 3:
                System.out.println("Digite o nome da Marca:");
                nome = scanner.nextLine();
                return marcaDAO.cadastrar(nome); 
            case 0:
                return "Operação cancelada.";
            default:
                return "Opção de cadastro inválida.";
        }
    }

    private static String handleExcluir(Scanner scanner) {
        System.out.println("\n--- Excluir por ID ---");
        System.out.println("O que deseja excluir?");
        System.out.println("1 - Produto");
        System.out.println("2 - Categoria");
        System.out.println("3 - Marca");
        System.out.println("0 - Voltar ao menu principal");

        int tipo = lerInteiro(scanner);
        int id;

        if (tipo == 0) return "Operação cancelada.";
        if (tipo < 1 || tipo > 3) {
            return "Opção de exclusão inválida.";
        }

        System.out.println("Digite o ID para excluir:");
        id = lerInteiro(scanner);
        if (id == -1) return "Entrada de ID inválida."; 

        switch (tipo) {
            case 1:
                return produtoDAO.excluirPorId(id); 
            case 2:
                return categoriaDAO.excluirPorId(id); 
            case 3:
                return marcaDAO.excluirPorId(id); 
            default:
                return "Erro inesperado."; 
        }
    }

    private static String handleExibirPorId(Scanner scanner) {
        System.out.println("\n--- Exibir por ID ---");
        System.out.println("O que deseja exibir?");
        System.out.println("1 - Produto");
        System.out.println("2 - Categoria");
        System.out.println("3 - Marca");
        System.out.println("0 - Voltar ao menu principal");

        int tipo = lerInteiro(scanner);
        int id;

        if (tipo == 0) return "Operação cancelada.";
        if (tipo < 1 || tipo > 3) {
            return "Opção de exibição inválida.";
        }

        System.out.println("Digite o ID para exibir:");
        id = lerInteiro(scanner);
        if (id == -1) return "Entrada de ID inválida.";

        switch (tipo) {
            case 1:
                return produtoDAO.exibirPorId(id); 
            case 2:
                return categoriaDAO.exibirPorId(id); 
            case 3:
                return marcaDAO.exibirPorId(id); 
            default:
                return "Erro inesperado.";
        }
    }

    private static String handleAlterar(Scanner scanner) {
        System.out.println("\n--- Alterar Dados ---");
        System.out.println("O que deseja alterar?");
        System.out.println("1 - Produto");
        System.out.println("2 - Categoria");
        System.out.println("3 - Marca");
        System.out.println("0 - Voltar ao menu principal");

        int tipo = lerInteiro(scanner);
        if (tipo == 0) return "Operação cancelada.";
        if (tipo < 1 || tipo > 3) {
            return "Opção de alteração inválida.";
        }

        System.out.println("Digite o ID para alterar:");
        int id = lerInteiro(scanner);
        if (id == -1) return "Entrada de ID inválida.";

        String dadosAtuais;
        String erroNaoEncontrado;

        switch (tipo) {
            case 1:
                dadosAtuais = produtoDAO.exibirPorId(id);
                erroNaoEncontrado = "Nenhum produto";
                break;
            case 2:
                dadosAtuais = categoriaDAO.exibirPorId(id);
                erroNaoEncontrado = "Nenhuma categoria";
                break;
            case 3:
                dadosAtuais = marcaDAO.exibirPorId(id);
                erroNaoEncontrado = "Nenhuma marca";
                break;
            default:
                return "Erro inesperado.";
        }

        System.out.println(dadosAtuais);

        if (dadosAtuais.startsWith(erroNaoEncontrado)) {
            return ""; 
        }
        
        System.out.println("Digite o novo nome:");
        String novoNome = scanner.nextLine();

        switch (tipo) {
            case 1:
                return produtoDAO.alterar(id, novoNome); 
            case 2:
                return categoriaDAO.alterar(id, novoNome); 
            case 3:
                return marcaDAO.alterar(id, novoNome); 
            default:
                return "Erro inesperado.";
        }
    }

    private static String handleExibirTodos(Scanner scanner) {
        System.out.println("\n--- Exibir Todos ---");
        System.out.println("O que deseja exibir?");
        System.out.println("1 - Produtos");
        System.out.println("2 - Categorias");
        System.out.println("3 - Marcas");
        System.out.println("0 - Voltar ao menu principal");

        int tipo = lerInteiro(scanner);

        switch (tipo) {
            case 1:
                return produtoDAO.exibirTodos(); 
            case 2:
                return categoriaDAO.exibirTodos(); 
            case 3:
                return marcaDAO.exibirTodos(); 
            case 0:
                return "Operação cancelada.";
            default:
                return "Opção de exibição inválida.";
        }
    }
}