package br.com.biblioteca.interfaceadapters.strategy;

import br.com.biblioteca.domain.entities.Livro;
import java.util.Comparator;
import java.util.List;

public class ListarPorTituloStrategy implements BookListingStrategy {

    @Override
    public List<Livro> listar(List<Livro> livros) {
        livros.sort(Comparator.comparing(Livro::getTitulo));
        return livros;
    }
}
