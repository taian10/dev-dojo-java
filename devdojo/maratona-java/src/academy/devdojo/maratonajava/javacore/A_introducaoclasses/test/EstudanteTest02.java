package academy.devdojo.maratonajava.javacore.A_introducaoclasses.test;

import academy.devdojo.maratonajava.javacore.A_introducaoclasses.domain.Estudante;

public class EstudanteTest02 {
    public static void main(String[] args) {
        Estudante estudante = new Estudante();
        Estudante estudante2 = new Estudante();

        System.out.println(estudante);

        System.out.println(estudante.idade = 21);
        System.out.println(estudante.sexo = 'M');
        System.out.println(estudante.nome = "Tica");

        System.out.println("===========");

        System.out.println(estudante2.idade = 15);
        System.out.println(estudante2.sexo = 'F');
        System.out.println(estudante2.nome = "Mika");
    }
}
