package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturasDeRepeticao03 {
    public static void main(String[] args) {
        // imprima os primeiros 25 numeros de um dado vaor. Por exemplo 50.

        int valorMaximo = 10;
        for (int i = 0; i <= valorMaximo; i++) {
            if (i > 5) {
                break; // o break tem que esta dentro de um switch ou loop nesse caso
            }
            System.out.println(i);

        }

    }
}
