package models;

public class Funcionario extends PessoaFisica {
    private int matricula;

    public Funcionario() {
        super();
    }

    public Funcionario(String nome, Long cpf, int matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public int getMatricula() {
        return this.matricula;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Funcionario: {\n");
        sb.append(" Matricula:").append(getMatricula()).append(",\n");
        sb.append(" Nome: ").append(super.getNome()).append(",\n");
        sb.append(" CPF: " ).append(super.getCpf()).append("\n");
        sb.append("}");
        return sb.toString();
    }
}