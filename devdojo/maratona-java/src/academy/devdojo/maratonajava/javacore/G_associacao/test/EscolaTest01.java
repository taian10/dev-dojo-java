package academy.devdojo.maratonajava.javacore.G_associacao.test;

import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Escola;
import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Professor;

public class EscolaTest01 {
    public static void main(String[] args) {

        // associacao muitos pra um unidirecional (MUITOS PROFESSORES PARA UMA ESCOLA)
        Professor professor1 = new Professor("Jiraya");
        Professor professor2 = new Professor("Loko");
        Professor[] professores = {professor1, professor2};
        Escola escola2 = new Escola("eudoro escola", professores);

        escola2.imprime();
    }
}
