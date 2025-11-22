package academy.devdojo.maratonajava.javacore.E_blocosinicializacao.domain;

public class Anime {
    private String nome;
    private int[] episodios;

    // 1- quando cria um obj primeiro é locado um espaço em memoria pro obj
    // 2 - cada atributo de classe é criado e inicializado com valores em default ou quer passo
    // 3 - bloco de inicializacao é executado
    // 4-  construtor é executado

    {
        System.out.print("dentro do bloco inicializacao");
        episodios = new int[100];
        for(int i = 0; i < episodios.length; i++ ){
            episodios[i] = i+1;
        }
        System.out.println();
    }

    public Anime(String nome){
        this.nome = nome;
    }

    public Anime() {
        for(int episodios : this.episodios){
            System.out.println(episodios + " ");
        }
    }

    public String getNome() {
        return nome;
    }

    public int[] getEpisodios() {
        return episodios;
    }
}
