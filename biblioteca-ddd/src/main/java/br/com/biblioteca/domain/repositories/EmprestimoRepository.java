package br.com.biblioteca.domain.repositories;

import br.com.biblioteca.domain.entities.Emprestimo;
import java.util.List;

public interface EmprestimoRepository {
    void save(Emprestimo emprestimo);
    Emprestimo findById(String id);
    List<Emprestimo> findAll();
    void update(Emprestimo emprestimo);
}
