package academy.devdojo.maratonajava.javacore.C_sobrecargametodos.test;

import academy.devdojo.maratonajava.javacore.C_sobrecargametodos.dominio.Anime;

public class AnimeTest01 {
    public static void main(String[] args) {
        Anime anime = new Anime();

//        anime.setNome("Demolidor");
//        anime.setTipo("TV");
//        anime.setEpisodios(12);
        anime.init("Demolidor ", "Serie", 12);
        anime.init("Demolidor 2", "Serie", 12, "Terror");
        anime.imprime();
    }
}
