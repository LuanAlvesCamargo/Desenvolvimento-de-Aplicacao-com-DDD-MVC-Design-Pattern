package br.com.biblioteca.infrastructure.repositories;

import br.com.biblioteca.domain.entities.Usuario;
import br.com.biblioteca.domain.repositories.UsuarioRepository;
import br.com.biblioteca.infrastructure.persistence.JsonDatabase;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositoryJson implements UsuarioRepository {

    private final JsonDatabase db = JsonDatabase.getInstance();
    private final Gson gson = db.gson();
    private final String KEY = "usuarios";

    private List<Usuario> readAll() {
        JsonElement el = db.get(KEY);
        if (el == null || el.isJsonNull()) return new ArrayList<>();
        Type t = new TypeToken<List<Usuario>>(){}.getType();
        List<Usuario> list = gson.fromJson(el, t);
        return list == null ? new ArrayList<>() : list;
    }

    private void writeAll(List<Usuario> list) {
        JsonElement el = gson.toJsonTree(list);
        db.put(KEY, el);
    }

    @Override
    public void save(Usuario usuario) {
        List<Usuario> list = readAll();
        list.add(usuario);
        writeAll(list);
    }

    @Override
    public Usuario findById(String id) {
        return readAll().stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Usuario> findAll() {
        return readAll();
    }
}
