package br.com.biblioteca.infrastructure.repositories;

import br.com.biblioteca.domain.entities.Livro;
import br.com.biblioteca.domain.repositories.LivroRepository;
import br.com.biblioteca.infrastructure.persistence.JsonDatabase;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LivroRepositoryJson implements LivroRepository {

    private final JsonDatabase db = JsonDatabase.getInstance();
    private final Gson gson = db.gson();
    private final String KEY = "livros";

    private List<Livro> readAll() {
        JsonElement el = db.get(KEY);
        if (el == null || el.isJsonNull()) return new ArrayList<>();
        Type t = new TypeToken<List<Livro>>(){}.getType();
        List<Livro> list = gson.fromJson(el, t);
        return list == null ? new ArrayList<>() : list;
    }

    private void writeAll(List<Livro> list) {
        JsonElement el = gson.toJsonTree(list);
        db.put(KEY, el);
    }

    @Override
    public void save(Livro livro) {
        List<Livro> list = readAll();
        list.add(livro);
        writeAll(list);
    }

    @Override
    public Livro findById(String id) {
        return readAll().stream().filter(l -> l.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Livro> findAll() {
        return readAll();
    }

    @Override
    public void update(Livro livro) {
        List<Livro> list = readAll().stream()
                .map(l -> l.getId().equals(livro.getId()) ? livro : l)
                .collect(Collectors.toList());
        writeAll(list);
    }
}
