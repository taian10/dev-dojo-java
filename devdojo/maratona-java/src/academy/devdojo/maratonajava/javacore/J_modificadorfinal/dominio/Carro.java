package academy.devdojo.maratonajava.javacore.J_modificadorfinal.dominio;

public class Carro {
    private String nome;
    public final Comprador COMPRADOR = new Comprador();

    // (final) é uma constante, colocamos quando não queremos que seja alterado nunca.
    public static final double VELOCIDADE_LIMITE = 250;

    public final void imprime(){
        System.out.println("Nome carro: " + this.nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
