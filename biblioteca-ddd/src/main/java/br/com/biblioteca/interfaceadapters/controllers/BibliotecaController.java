package br.com.biblioteca.interfaceadapters.controllers;

import br.com.biblioteca.application.services.EmprestimoService;
import br.com.biblioteca.application.services.LivroService;
import br.com.biblioteca.application.services.UsuarioService;
import br.com.biblioteca.domain.entities.Emprestimo;
import br.com.biblioteca.domain.entities.Livro;
import br.com.biblioteca.domain.entities.Usuario;
import br.com.biblioteca.interfaceadapters.strategy.BookListingStrategy;

import java.util.List;
import java.util.UUID;

public class BibliotecaController {

    private final LivroService livroService;
    private final UsuarioService usuarioService;
    private final EmprestimoService emprestimoService;

    public BibliotecaController(LivroService livroService,
                                UsuarioService usuarioService,
                                EmprestimoService emprestimoService) {
        this.livroService = livroService;
        this.usuarioService = usuarioService;
        this.emprestimoService = emprestimoService;
    }

    public void cadastrarLivro(String titulo, String autor) {
        String id = "LIV-" + UUID.randomUUID();
        // sua implementação de LivroService espera (id, titulo, autor) — mantemos assim
        livroService.cadastrar(id, titulo, autor);
    }

    public void cadastrarUsuario(String nome, String email) {
        String id = "USR-" + UUID.randomUUID();
        usuarioService.cadastrar(id, nome, email);
    }

    public Emprestimo realizarEmprestimo(String livroId, String usuarioId) {
        return emprestimoService.realizarEmprestimo(livroId, usuarioId);
    }

    public boolean devolverEmprestimo(String emprestimoId) {
        return emprestimoService.devolverEmprestimo(emprestimoId);
    }

    public List<Livro> listarLivros(BookListingStrategy strategy) {
        List<Livro> todos = livroService.listar();
        return strategy.listar(todos);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioService.listar();
    }
}
