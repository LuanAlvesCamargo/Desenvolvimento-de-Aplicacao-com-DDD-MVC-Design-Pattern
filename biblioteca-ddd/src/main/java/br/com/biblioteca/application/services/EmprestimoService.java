package br.com.biblioteca.application.services;

import br.com.biblioteca.domain.entities.Emprestimo;
import br.com.biblioteca.domain.entities.Livro;
import br.com.biblioteca.domain.repositories.EmprestimoRepository;
import br.com.biblioteca.domain.repositories.LivroRepository;

import java.util.List;
import java.util.UUID;

public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepo;
    private final LivroRepository livroRepo;

    public EmprestimoService(EmprestimoRepository emprestimoRepo, LivroRepository livroRepo) {
        this.emprestimoRepo = emprestimoRepo;
        this.livroRepo = livroRepo;
    }

    // cria um empréstimo (retorna criado ou null se não for possível)
    public Emprestimo realizarEmprestimo(String livroId, String usuarioId) {
        Livro livro = livroRepo.findById(livroId);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não encontrado: " + livroId);
        }
        if (!livro.isDisponivel()) {
            return null; // já emprestado
        }

        // marca indisponível e atualiza repositório
        livro.emprestar();
        livroRepo.update(livro);

        Emprestimo e = new Emprestimo("EMP-" + UUID.randomUUID(), livroId, usuarioId);
        emprestimoRepo.save(e);
        return e;
    }

    public boolean devolverEmprestimo(String emprestimoId) {
        Emprestimo e = emprestimoRepo.findById(emprestimoId);
        if (e == null || !e.isAtivo()) return false;

        e.devolver();
        emprestimoRepo.update(e);

        Livro livro = livroRepo.findById(e.getLivroId());
        if (livro != null) {
            livro.devolver();
            livroRepo.update(livro);
        }
        return true;
    }

    // consultas auxiliares
    public List<Emprestimo> listar() {
        return emprestimoRepo.findAll();
    }

    public Emprestimo buscarPorId(String id) {
        return emprestimoRepo.findById(id);
    }
}
