package model;

public class Prateleira {
    
    private String nome;

    public Prateleira(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        // Como é apenas o nome, salvamos a linha puramente com o texto dela
        return nome;
    }
}
