package br.com.biblioteca.interfaceadapters.views;

import br.com.biblioteca.domain.entities.Livro;
import br.com.biblioteca.domain.entities.Usuario;
import br.com.biblioteca.domain.entities.Emprestimo;

import java.util.List;

public class ConsoleView {

    public void mostrarMenu() {
        System.out.println("\n===== SISTEMA BIBLIOTECA =====");
        System.out.println("1 - Cadastrar Livro");
        System.out.println("2 - Cadastrar Usuário");
        System.out.println("3 - Realizar Empréstimo");
        System.out.println("4 - Listar Livros (Strategy)");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    public void mostrarLivros(List<Livro> livros) {
        System.out.println("\n📚 LIVROS:");
        livros.forEach(l ->
                System.out.println(l.getId() + " | " + l.getTitulo() + " | " + l.getAutor() + " | Disponível: " + l.isDisponivel())
        );
    }

    public void mostrarUsuarios(List<Usuario> usuarios) {
        System.out.println("\n👤 USUÁRIOS:");
        usuarios.forEach(u ->
                System.out.println(u.getId() + " | " + u.getNome() + " | " + u.getEmail())
        );
    }

    public void mostrarMensagem(String msg) {
        System.out.println(msg);
    }
}
