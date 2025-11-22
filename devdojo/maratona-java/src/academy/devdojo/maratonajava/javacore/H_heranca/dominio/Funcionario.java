package academy.devdojo.maratonajava.javacore.H_heranca.dominio;

public class Funcionario extends Pessoa{
    private double salario;

    static {
        System.out.println("dentro do bloco inicializacao estatico funcionario ");
    }
    {
        System.out.println("dentro do bloco inicializacao não estatico funcionario 1");
    }
    {
        System.out.println("dentro do bloco inicializacao não estatico funcionario 2");
    }


    public Funcionario(String nome) {
        super(nome);
        System.out.println("dentro do construtor funcionario");
    }

    public void imprime(){
        // super é para executar o método da classe que é extendida e depois executa esse método que é referenciado a classe extendida
        super.imprime();
        System.out.println("Salario: " + this.salario);
    }

    public void relatorioPagamento(){
        System.out.println("Eu " + this.nome + " recebi o salario de " + this.salario);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
