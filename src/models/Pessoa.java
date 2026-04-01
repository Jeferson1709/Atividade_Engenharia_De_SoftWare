package models;

public class Pessoa {

    private String nome;

    public Pessoa() {

    }

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pessoa{\n");
        sb.append(" nome: ").append(nome).append("\n");
        sb.append("}\n");
        return sb.toString();
    }

}