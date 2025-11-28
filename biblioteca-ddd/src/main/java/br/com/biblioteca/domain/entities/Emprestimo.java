package br.com.biblioteca.domain.entities;

import java.time.LocalDate;

public class Emprestimo {

    private String id;
    private String livroId;
    private String usuarioId;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(String id, String livroId, String usuarioId) {
        this.id = id;
        this.livroId = livroId;
        this.usuarioId = usuarioId;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = null; // ainda não devolvido
    }

    public String getId() {
        return id;
    }

    public String getLivroId() {
        return livroId;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void devolver() {
        this.dataDevolucao = LocalDate.now();
    }

    public boolean isAtivo() {
        return dataDevolucao == null;
    }
}
