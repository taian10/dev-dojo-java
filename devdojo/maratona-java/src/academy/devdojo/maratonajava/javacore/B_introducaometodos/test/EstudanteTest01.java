package academy.devdojo.maratonajava.javacore.B_introducaometodos.test;

import academy.devdojo.maratonajava.javacore.B_introducaometodos.dominio.Estudante;
import academy.devdojo.maratonajava.javacore.B_introducaometodos.dominio.ImpressoraEstudante;

public class EstudanteTest01 {
    public static void main(String[] args) {


        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();


        estudante01.idade = 27;
        estudante01.nome = "Taian";
        estudante01.sexo = 'M';


        estudante02.idade = 27;
        estudante02.nome = "Mika";
        estudante02.sexo = 'F';

        impressora.imprime(estudante01);
        impressora.imprime(estudante01);

        System.out.println("*************");

        impressora.imprime(estudante01);
        impressora.imprime(estudante02);
        impressora.imprime(estudante02);

//
//        System.out.println(estudante01.nome);
//        System.out.println(estudante01.sexo);
//        System.out.println(estudante01.idade);
//
//        System.out.println("=============================");
//
//        System.out.println(estudante02.nome);
//        System.out.println(estudante02.sexo);
//        System.out.println(estudante02.idade);


    }
}
