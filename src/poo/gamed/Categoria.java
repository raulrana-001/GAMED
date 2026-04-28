package poo.gamed;

import java.io.Serializable;

public class Categoria implements Serializable {
    private static final long serialVersionUID = 5L;
    private String nome;

    public Categoria(String nome) {
        this.nome = nome.toUpperCase();
    }
    // Getters e setters
    public String getNome() { return nome; }

}
