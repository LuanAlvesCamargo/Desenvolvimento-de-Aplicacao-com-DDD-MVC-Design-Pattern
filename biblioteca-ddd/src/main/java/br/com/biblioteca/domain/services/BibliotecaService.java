package br.com.biblioteca.domain.services;

import br.com.biblioteca.domain.entities.Livro;
import br.com.biblioteca.domain.entities.Emprestimo;
import br.com.biblioteca.domain.repositories.LivroRepository;
import br.com.biblioteca.domain.repositories.EmprestimoRepository;

public class BibliotecaService {

    private final LivroRepository livroRepository;
    private final EmprestimoRepository emprestimoRepository;

    public BibliotecaService(LivroRepository livroRepository, EmprestimoRepository emprestimoRepository) {
        this.livroRepository = livroRepository;
        this.emprestimoRepository = emprestimoRepository;
    }

    public boolean emprestarLivro(String livroId, String usuarioId) {
        Livro livro = livroRepository.findById(livroId);

        if (livro == null || !livro.isDisponivel()) {
            return false;
        }

        livro.emprestar();
        livroRepository.update(livro);

        Emprestimo emprestimo = new Emprestimo(
                "EMP-" + System.currentTimeMillis(),
                livroId,
                usuarioId
        );

        emprestimoRepository.save(emprestimo);

        return true;
    }

    public boolean devolverLivro(String emprestimoId) {
        Emprestimo emprestimo = emprestimoRepository.findById(emprestimoId);

        if (emprestimo == null || !emprestimo.isAtivo()) {
            return false;
        }

        emprestimo.devolver();
        emprestimoRepository.update(emprestimo);

        Livro livro = livroRepository.findById(emprestimo.getLivroId());
        livro.devolver();
        livroRepository.update(livro);

        return true;
    }
}
