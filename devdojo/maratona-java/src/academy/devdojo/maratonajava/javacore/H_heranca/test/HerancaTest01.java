package academy.devdojo.maratonajava.javacore.H_heranca.test;

import academy.devdojo.maratonajava.javacore.H_heranca.dominio.Endereco;
import academy.devdojo.maratonajava.javacore.H_heranca.dominio.Funcionario;
import academy.devdojo.maratonajava.javacore.H_heranca.dominio.Pessoa;

public class HerancaTest01 {
    public static void main(String[] args) {
        Endereco endereco = new Endereco();
        endereco.setRua("Rua Ivaldo Vital Pereira");
        endereco.setCep("04937-020");

        Pessoa pessoa = new Pessoa("Lucas");
        pessoa.setCpf("41992657831");
        pessoa.setEndereco(endereco);

        pessoa.imprime();
        System.out.println("---------------------");

        Funcionario funcionario = new Funcionario("Brenda");
        funcionario.setCpf("000101010");
        funcionario.setSalario(2300.0);
        funcionario.setEndereco(endereco);
        funcionario.imprime();
    }
}
