import models.Funcionario;
import models.Pessoa;
import models.PessoaFisica;
import models.PessoaJuridica;

public class Main {
    public static void main(String[] args) {
        // Implementando a Classe Pessoa.
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Carlos Almeida");
        System.out.println(pessoa.toString());
        
        //Implementando a Classe Pessoa Fisica.
        PessoaFisica pessoaFisica = new PessoaFisica();
        pessoaFisica.setNome("Lucas Silva");
        pessoaFisica.setCpf(2321412l);
        System.out.println(pessoaFisica.toString());
        
        
        //Implementando a Classe Pessoa Juridica.
        PessoaJuridica pessoaJuridica = new PessoaJuridica();
        pessoaJuridica.setNome("Luiza Dolores");
        pessoaJuridica.setCnpj(41131412l);
        System.out.println(pessoaJuridica.toString());
        
        
        //Implementando a Classe Funcionario.
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Jeferson Alves");
        funcionario.setCpf(314314123l);
        funcionario.setMatricula(1);
        System.out.println(funcionario.toString());
        
    }
}