package models;

public class PessoaJuridica extends Pessoa {
    private Long cnpj;

    public PessoaJuridica() {
        super();
    }

    public PessoaJuridica(String nome, Long cnpj) {
        super(nome);
        this.cnpj = cnpj;
    }

    public Long getCnpj() {
        return this.cnpj;
    }

    public void setCnpj(Long cnpj) {
        this.cnpj = cnpj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pessoa Juridica: {\n");
        sb.append(" Nome:").append(super.getNome()).append(",\n");
        sb.append(" Cnpj:").append(getCnpj()).append("\n");
        sb.append("}\n");
        return sb.toString();
    }

}