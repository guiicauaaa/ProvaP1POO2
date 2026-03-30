package com.example.provap1poo2;
public class Cliente {
    private int id;
    private String nome;
    private String email;

    public Cliente(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }

    // Formata os dados exatamente como exigido para o arquivo
    public String toCsvFormato() {
        return id + "," + nome + "," + email;
    }
}