package br.com.biblioteca.interfaceadapters.strategy;

import br.com.biblioteca.domain.entities.Livro;
import java.util.List;
import java.util.stream.Collectors;

public class ListarSomenteDisponiveisStrategy implements BookListingStrategy {

    @Override
    public List<Livro> listar(List<Livro> livros) {
        return livros.stream()
                .filter(Livro::isDisponivel)
                .collect(Collectors.toList());
    }
}
