package br.com.biblioteca.domain.repositories;

import br.com.biblioteca.domain.entities.Livro;
import java.util.List;

public interface LivroRepository {
    void save(Livro livro);
    Livro findById(String id);
    List<Livro> findAll();
    void update(Livro livro);
}
