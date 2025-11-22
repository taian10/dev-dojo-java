package academy.devdojo.maratonajava.javacore.F_modificadoresestatico.domain;

public class Anime {
    private String nome;
    private static int[] episodios;

    // 0 - Bloco de inicializacao estático da superclasse é executado quando a JVM carregar a classe
    // 1- quando cria um obj primeiro é locado um espaço em memoria pro obj
    // 2 - cada atributo de classe é criado e inicializado com valores em default ou quer passo
    // 3 - bloco de inicializacao é executado
    // 4-  construtor é executado

    static {
        System.out.println("dentro do bloco inicializacao");
        episodios = new int[100];
        for(int i = 0; i < episodios.length; i++ ){
            episodios[i] = i+1;
        }
    }

//    public Anime(String nome){
//        this.nome = nome;
//    }

    public Anime() {
        for(int episodios : Anime.episodios){
            System.out.print(episodios + " ");
        }
        System.out.println();
    }

    public String getNome() {
        return nome;
    }

    public int[] getEpisodios() {
        return episodios;
    }
}
