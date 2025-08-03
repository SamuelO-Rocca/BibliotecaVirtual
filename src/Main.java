import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        Cliente cliente = new Cliente();
        int opcao;

        do {
            System.out.println("####### MENU PRINCIPAL #######");
            System.out.println("1 - Livro");
            System.out.println("2 - Visualizar Livros");
            System.out.println("3 - Usuário");
            System.out.println("4 - Visualizar Usuários");
            System.out.println("0 - Sair");
            System.out.print("Selecione uma das opções: ");
            opcao = sc.nextInt();
            sc.nextLine(); // consome enter

            switch (opcao) {
                case 1:
                    menuLivro(sc, biblioteca);
                    break;
                case 2:
                    System.out.println("####### RELATÓRIO DE LIVROS #######");
                    biblioteca.listarLivros();
                    pause(sc);
                    break;
                case 3:
                    menuUsuario(sc, cliente);
                    break;
                case 4:
                    System.out.println("####### RELATÓRIO DE USUÁRIOS #######");
                    cliente.listarUsuarios();
                    pause(sc);
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    pause(sc);
            }
        } while (opcao != 0);

        sc.close();
    }

    // Submenu Livro
    public static void menuLivro(Scanner sc, Biblioteca biblioteca) {
        int opcao;
        do {
            System.out.println("####### MENU LIVRO #######");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Apagar Livro por Título");
            System.out.println("3 - Apagar TODOS os Livros");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Nome do Autor: ");
                String autor = sc.nextLine();
                System.out.print("Ano do Livro: ");
                int ano = sc.nextInt();
                sc.nextLine();
                System.out.print("Título do Livro: ");
                String titulo = sc.nextLine();
                System.out.print("Vai usar o livro (sim/não): ");
                String status = sc.nextLine();

                Biblioteca.Livro livro = new Biblioteca.Livro(ano, autor, titulo, status);
                biblioteca.adicionarLivro(livro);

                System.out.println("\nLivro cadastrado com sucesso!");
                pause(sc);
            } else if (opcao == 2) {
                System.out.print("Digite o título do livro para apagar: ");
                String titulo = sc.nextLine();
                boolean apagou = biblioteca.apagarLivroPorTitulo(titulo);
                if (apagou) {
                    System.out.println("Livro removido com sucesso.");
                } else {
                    System.out.println("Livro não encontrado.");
                }
                pause(sc);
            } else if (opcao == 3) {
                biblioteca.apagarTodosLivros();
                System.out.println("Todos os livros foram removidos.");
                pause(sc);
            }
        } while (opcao != 0);
    }

    // Submenu Usuário
    public static void menuUsuario(Scanner sc, Cliente cliente) {
        int opcao;
        do {
            System.out.println("####### MENU USUÁRIO #######");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Apagar Usuário por Nome");
            System.out.println("3 - Apagar TODOS os Usuários");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("ID do Usuário: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Nome do Usuário: ");
                String nome = sc.nextLine();

                Cliente.Usuario usuario = new Cliente.Usuario(id, nome);
                cliente.adicionarUsuario(usuario);

                System.out.println("\nUsuário cadastrado com sucesso!");
                pause(sc);
            } else if (opcao == 2) {
                System.out.print("Digite o nome do usuário para apagar: ");
                String nome = sc.nextLine();
                boolean apagou = cliente.apagarUsuarioPorNome(nome);
                if (apagou) {
                    System.out.println("Usuário removido com sucesso.");
                } else {
                    System.out.println("Usuário não encontrado.");
                }
                pause(sc);
            } else if (opcao == 3) {
                cliente.apagarTodosUsuarios();
                System.out.println("Todos os usuários foram removidos.");
                pause(sc);
            }
        } while (opcao != 0);
    }

    // Pausar tela até pressionar ENTER
    public static void pause(Scanner sc) {
        System.out.println("\nPressione ENTER para continuar...");
        sc.nextLine();
    }
}
