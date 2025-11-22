package academy.devdojo.maratonajava.javacore.B_introducaometodos.dominio;

import java.util.Arrays;

public class Funcionario {

    private String nome;
    private int idade;
    private double[] salarios;
    private double media;

    public void imprimeDados() {
        System.out.println(this.nome);
        System.out.println(this.idade);
        if (salarios == null) {
            return;
        }
        for (double salario : salarios) {
            System.out.println(salario + " ");
        }
        mediaSalariosFor();
    }

    public void mediaSalarios() {
        System.out.println((salarios[0] + salarios[1] + salarios[2]) / 3);
    }

    public void mediaSalariosSteam() {
        System.out.println((Arrays.stream(salarios).sum()) / salarios.length);
    }

    public void mediaSalariosFor() {

        if (salarios == null) {
            return;
        }

        for (double salario : salarios) {
            media += salario;
        }
        media /= salarios.length;
        System.out.println("Media salarial " + media);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double[] getSalarios() {
        return salarios;
    }

    public void setSalarios(double[] salarios) {
        this.salarios = salarios;
    }

    public double getMedia() {
        return media;
    }
}
