package models;

public class PessoaFisica extends Pessoa {
    Long cpf;

    public PessoaFisica() {
        super();
    }

    public PessoaFisica(String nome, Long cpf) {
        super(nome);
        this.cpf = cpf;
    }

    public Long getCpf() {
        return this.cpf;
    }

    public void setCpf(Long cpf) {
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PessoaFisica: {\n");
        sb.append(" Nome:").append(super.getNome()).append(",\n");
        sb.append(" CPF:").append(getCpf()).append(",\n");
        sb.append("}\n");
        return sb.toString();
    }

}
