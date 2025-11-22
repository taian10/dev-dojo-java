package academy.devdojo.maratonajava.javacore.G_associacao.test;

import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Aluno;
import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Local;
import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Professor;
import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Seminario;

public class AssosicacaoTest01 {
    public static void main(String[] args) {
        Local local = new Local("Rua Ivaldo");
        Aluno aluno = new Aluno("Taian", 18);
        Aluno aluno1 = new Aluno("Lara", 8);
        Professor professor = new Professor("Mika", "Matematica");

        Aluno[] alunosParaSeminario = {};
        Seminario seminario = new Seminario("Onde achar one piece", alunosParaSeminario, local);

        Seminario[] seminariosDisponiveis = {seminario};
        professor.setSeminarios(seminariosDisponiveis);

        professor.imprime();

    }
}
