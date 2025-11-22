package academy.devdojo.maratonajava.javacore.A_introducaoclasses.test;

import academy.devdojo.maratonajava.javacore.A_introducaoclasses.domain.Professor;

public class ProfessorTest01 {
    public static void main(String[] args) {

        Professor professor = new Professor();
        professor.nome = "Taian M Machado";
        professor.idade = 21;
        professor.sexo = 'M';

        System.out.println("Nome: " + professor.nome + " - Idade: " + professor.idade + " - Sexo: " + professor.sexo);
    }
}
