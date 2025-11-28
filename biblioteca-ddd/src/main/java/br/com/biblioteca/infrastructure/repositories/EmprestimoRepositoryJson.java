package br.com.biblioteca.infrastructure.repositories;

import br.com.biblioteca.domain.entities.Emprestimo;
import br.com.biblioteca.domain.entities.Livro;
import br.com.biblioteca.domain.entities.Usuario;
import br.com.biblioteca.domain.repositories.EmprestimoRepository;
import br.com.biblioteca.infrastructure.persistence.JsonDatabase;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmprestimoRepositoryJson implements EmprestimoRepository {

    private final JsonDatabase db = JsonDatabase.getInstance();
    private final Gson gson = db.gson();
    private final String KEY = "emprestimos";

    private List<Emprestimo> readAll() {
        JsonElement el = db.get(KEY);
        if (el == null || el.isJsonNull()) return new ArrayList<>();
        Type t = new TypeToken<List<Emprestimo>>(){}.getType();
        List<Emprestimo> list = gson.fromJson(el, t);
        return list == null ? new ArrayList<>() : list;
    }

    private void writeAll(List<Emprestimo> list) {
        JsonElement el = gson.toJsonTree(list);
        db.put(KEY, el);
    }

    @Override
    public void save(Emprestimo emprestimo) {
        List<Emprestimo> list = readAll();
        list.add(emprestimo);
        writeAll(list);
    }

    @Override
    public Emprestimo findById(String id) {
        return readAll().stream().filter(e -> e.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Emprestimo> findAll() {
        return readAll();
    }

    @Override
    public void update(Emprestimo emprestimo) {
        List<Emprestimo> updated = readAll().stream()
                .map(e -> e.getId().equals(emprestimo.getId()) ? emprestimo : e)
                .collect(Collectors.toList());
        writeAll(updated);
    }
}
