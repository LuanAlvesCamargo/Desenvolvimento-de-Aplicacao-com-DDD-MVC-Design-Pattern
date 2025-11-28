package br.com.biblioteca.interfaceadapters.strategy;

import br.com.biblioteca.domain.entities.Livro;
import java.util.List;

public interface BookListingStrategy {
    List<Livro> listar(List<Livro> livros);
}
