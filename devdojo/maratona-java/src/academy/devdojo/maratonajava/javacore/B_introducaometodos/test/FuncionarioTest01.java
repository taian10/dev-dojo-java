package academy.devdojo.maratonajava.javacore.B_introducaometodos.test;

import academy.devdojo.maratonajava.javacore.B_introducaometodos.dominio.Funcionario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        funcionario.setNome("Taian");
        funcionario.setIdade(27);
        funcionario.setSalarios(new double[]{1000.00, 200.15, 3000.0});


        funcionario.imprimeDados();
        System.out.println();

        System.out.println("media salarios:");
        funcionario.mediaSalarios();

        System.out.println("=======================");

        System.out.println("media usando steam: ");
        funcionario.mediaSalariosSteam();

        System.out.println("media usando for: ");
        funcionario.mediaSalariosFor();

        System.out.println("Média " + funcionario.getMedia());
    }
}
