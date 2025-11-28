package br.com.biblioteca.domain.repositories;

import br.com.biblioteca.domain.entities.Usuario;
import java.util.List;

public interface UsuarioRepository {
    void save(Usuario usuario);
    Usuario findById(String id);
    List<Usuario> findAll();
}
