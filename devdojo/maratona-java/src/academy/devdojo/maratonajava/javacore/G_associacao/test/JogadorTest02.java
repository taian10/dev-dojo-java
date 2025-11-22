package academy.devdojo.maratonajava.javacore.G_associacao.test;

import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Jogador;
import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Time;

public class JogadorTest02 {
    public static void main(String[] args) {

        //associacao unidirecional um pra muito (uma selecao pra muitos jogadores)
        Jogador jogador1 = new Jogador("Pelé");
        Jogador jogador2 = new Jogador("Cafu");

        Time time = new Time("Seleção Brasileira");

        jogador1.setTime(time);
        jogador2.setTime(time);
        System.out.println("------------");
        jogador1.imprime();
        jogador2.imprime();
    }
}
