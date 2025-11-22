package academy.devdojo.maratonajava.javacore.G_associacao.test;

import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Jogador;
import academy.devdojo.maratonajava.javacore.G_associacao.dominio.Time;

public class JogadorTest03 {
    public static void main(String[] args) {

        //associacao bidirecional
        Jogador jogador1 = new Jogador("Pelé");
        Jogador jogador2 = new Jogador("Maradona");
        Time time1 = new Time("Brasil");
        Jogador[] jogadores = {jogador1, jogador2};

        jogador1.setTime(time1);
        jogador2.setTime(time1);

        time1.setJogadores(jogadores);

        System.out.println("----- Jogador -----");
        jogador1.imprime();
        jogador2.imprime();

        System.out.println("----- Time -----");
        time1.imprime();
    }
}
