package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays01 {
    public static void main(String[] args) {

        int [] idades = new int[3];

        idades[0] = 21;
        idades[1] = 15;
        idades[2] = 11;

        System.out.println(idades[0]);
        System.out.println(idades[1]);
        System.out.println(idades[2]);

        System.out.println();

        // o for vare todo o aray e imprime
        for(int i = 0; i < idades.length; i++){
            System.out.println(idades[i]);
        }

        System.out.println();

        System.out.println("imprime o tamanho do array: " + idades.length);

    }
}
