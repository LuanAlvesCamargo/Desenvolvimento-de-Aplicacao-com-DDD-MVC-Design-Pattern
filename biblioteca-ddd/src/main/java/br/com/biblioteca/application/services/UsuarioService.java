package br.com.biblioteca.application.services;

import br.com.biblioteca.domain.entities.Usuario;
import br.com.biblioteca.domain.repositories.UsuarioRepository;

import java.util.List;

public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(String id, String nome, String email) {
        Usuario usuario = new Usuario(id, nome, email);
        repository.save(usuario);
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Usuario buscarPorId(String id) {
        return repository.findById(id);
    }
}
