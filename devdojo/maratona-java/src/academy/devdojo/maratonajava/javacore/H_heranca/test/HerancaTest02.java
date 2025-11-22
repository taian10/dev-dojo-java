package academy.devdojo.maratonajava.javacore.H_heranca.test;

import academy.devdojo.maratonajava.javacore.H_heranca.dominio.Funcionario;

public class HerancaTest02 {
    // 0 - Bloco de inicializacao estático da superclasse é executado quando a JVM carregar a classe pai(superclasse).
    // 1 - Bloco de inicializacao estático da subclasse é executado quando a JVM carregar a classe filha(subclasse).
    // 2 - Alocado espaço em memoria pro objeto da classe pai(superclasse).
    // 3 - Cada atributo da classe pai(superclasse) é criado e inicializado com valores default ou o que for passado.
    // 4 - Bloco de inicializacao da classe pai(superclasse) é executado na ordem em que aparece.
    // 5 - Construtor é executado da classe pai(superclasse).
    // 6 - Alocado espaço em memoria pro objeto da classe filha(subclasse).
    // 7 - Cada atributo da classe filha(subclasse) é criado e inicializado com valores default ou o que passado.
    // 8 - Bloco de inicializacao da classe filha(subclasse) é executado na ordem em que aparece.
    // 9 - Construtor é executado da classe filha(subclasse).
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario("Brenda");

    }
}
