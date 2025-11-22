package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays02 {
    public static void main(String[] args) {

        String [] nomes = new String[3];
        nomes[0] = "Goku";
        nomes[1] = "Kurosaki";
        nomes[2] = "Luffy";

        for(int i = 0; i < nomes.length; i++ ){
            System.out.println(nomes[i]);
        }

        System.out.println();

        nomes = new String[4];
        nomes[0] = "Taian";
        nomes[1] = "Mika";
        nomes[2] = "Tica";
        nomes[3] = "Mae";

        for(int i = 0; i < nomes.length; i++ ){
            System.out.println(nomes[i]);
        }

    }
}
