package br.com.biblioteca.application.services;

import br.com.biblioteca.domain.entities.Livro;
import br.com.biblioteca.domain.repositories.LivroRepository;

import java.util.List;

public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(String id, String titulo, String autor) {
        Livro livro = new Livro(id, titulo, autor);
        repository.save(livro);
    }

    public List<Livro> listar() {
        return repository.findAll();
    }

    public Livro buscarPorId(String id) {
        return repository.findById(id);
    }
}
