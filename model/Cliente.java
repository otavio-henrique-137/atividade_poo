package model;

public class Cliente {
    private int id;
    private String nome;
    private String telefone;
    private String email;

    public Cliente(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public Cliente(int id, String nome, String telefone, String email) {
        this(nome, telefone, email);
        this.id = id;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Telefone: %s | Email: %s", id, nome, telefone, email);
    }
}