package br.com.biblioteca;

import br.com.biblioteca.application.services.LivroService;
import br.com.biblioteca.application.services.UsuarioService;
import br.com.biblioteca.application.services.EmprestimoService;

import br.com.biblioteca.interfaceadapters.controllers.BibliotecaController;
import br.com.biblioteca.interfaceadapters.strategy.BookListingStrategy;
import br.com.biblioteca.interfaceadapters.strategy.ListarPorTituloStrategy;
import br.com.biblioteca.interfaceadapters.strategy.ListarSomenteDisponiveisStrategy;
import br.com.biblioteca.interfaceadapters.views.ConsoleView;

import br.com.biblioteca.infrastructure.repositories.LivroRepositoryJson;
import br.com.biblioteca.infrastructure.repositories.UsuarioRepositoryJson;
import br.com.biblioteca.infrastructure.repositories.EmprestimoRepositoryJson;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // =============== INFRASTRUCTURE ===============
        LivroRepositoryJson livroRepo = new LivroRepositoryJson();
        UsuarioRepositoryJson usuarioRepo = new UsuarioRepositoryJson();
        EmprestimoRepositoryJson emprestimoRepo = new EmprestimoRepositoryJson();

        // =============== APPLICATION SERVICES =========
        LivroService livroService = new LivroService(livroRepo);
        UsuarioService usuarioService = new UsuarioService(usuarioRepo);
        EmprestimoService emprestimoService = new EmprestimoService(emprestimoRepo, livroRepo);

        // =============== CONTROLLER ===================
        BibliotecaController controller = new BibliotecaController(
                livroService,
                usuarioService,
                emprestimoService
        );

        // =============== VIEW =========================
        ConsoleView view = new ConsoleView();
        Scanner input = new Scanner(System.in);

        while (true) {
            view.mostrarMenu();
            int opcao = input.nextInt();
            input.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> {
                    System.out.print("Título: ");
                    String titulo = input.nextLine();
                    System.out.print("Autor: ");
                    String autor = input.nextLine();
                    controller.cadastrarLivro(titulo, autor);
                }
                case 2 -> {
                    System.out.print("Nome: ");
                    String nome = input.nextLine();
                    System.out.print("Email: ");
                    String email = input.nextLine();
                    controller.cadastrarUsuario(nome, email);
                }
                case 3 -> {
                    System.out.print("ID Livro: ");
                    String idLivro = input.nextLine();
                    System.out.print("ID Usuário: ");
                    String idUsuario = input.nextLine();
                    controller.realizarEmprestimo(idLivro, idUsuario);
                }
                case 4 -> {
                    System.out.println("\nComo deseja listar?");
                    System.out.println("1 - Por título");
                    System.out.println("2 - Somente disponíveis");
                    int opc = input.nextInt();

                    BookListingStrategy strategy =
                            (opc == 1) ? new ListarPorTituloStrategy() : new ListarSomenteDisponiveisStrategy();

                    view.mostrarLivros(controller.listarLivros(strategy));
                }
                case 0 -> {
                    System.out.println("Encerrando...");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}
