package br.com.biblioteca.infrastructure.persistence;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Singleton simples que mantém um Map<String, JsonElement> e persiste em data/biblioteca.json
 */
public class JsonDatabase {
    private static JsonDatabase instance;
    private final Path path;
    private final Gson gson;
    private Map<String, JsonElement> data;

    private JsonDatabase(String filePath) {
        this.path = Paths.get(filePath);
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        load();
    }

    public static synchronized JsonDatabase getInstance() {
        if (instance == null) {
            instance = new JsonDatabase("data/biblioteca.json");
        }
        return instance;
    }

    private synchronized void load() {
        try {
            if (!Files.exists(path)) {
                data = new HashMap<>();
                persist(); // cria arquivo inicial
                return;
            }
            try (Reader r = Files.newBufferedReader(path)) {
                Type t = new TypeToken<Map<String, JsonElement>>(){}.getType();
                data = gson.fromJson(r, t);
                if (data == null) data = new HashMap<>();
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar JSON DB", e);
        }
    }

    public synchronized void persist() {
        try {
            if (!Files.exists(path.getParent())) Files.createDirectories(path.getParent());
            try (Writer w = Files.newBufferedWriter(path)) {
                gson.toJson(data, w);
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao persistir JSON DB", e);
        }
    }

    public synchronized JsonElement get(String key) {
        return data.get(key);
    }

    public synchronized void put(String key, JsonElement value) {
        data.put(key, value);
        persist();
    }

    public Gson gson() {
        return gson;
    }
}
