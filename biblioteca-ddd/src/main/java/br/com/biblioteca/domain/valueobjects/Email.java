package br.com.biblioteca.domain.valueobjects;

public class Email {

    private String endereco;

    public Email(String endereco) {
        if (!endereco.contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }
        this.endereco = endereco;
    }

    public String getEndereco() {
        return endereco;
    }
}
