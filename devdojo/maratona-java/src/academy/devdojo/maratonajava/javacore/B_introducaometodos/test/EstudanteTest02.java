package academy.devdojo.maratonajava.javacore.B_introducaometodos.test;

import academy.devdojo.maratonajava.javacore.B_introducaometodos.dominio.Estudante;

public class EstudanteTest02 {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();

        estudante01.idade = 27;
        estudante01.nome = "Taian";
        estudante01.sexo = 'M';

        estudante02.idade = 27;
        estudante02.nome = "Mika";
        estudante02.sexo = 'F';

        estudante01.imprime();
        estudante02.imprime();

    }
}
