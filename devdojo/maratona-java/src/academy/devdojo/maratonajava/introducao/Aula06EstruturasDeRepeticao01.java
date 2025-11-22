package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturasDeRepeticao01 {
    public static void main(String[] args) {
        // while, do while, for


        // while faz enquanto for verdadeiro
        int count = 0;
        while(count < 10){
            System.out.println(count++);

        }

        //do-while executa depois faça
        do {
            System.out.println("dendo do do do-while " + count );
            count++;

        } while (count < 20);


        //for
        for (int i = 0; i <= 10; i++ ){
            System.out.println("for"   + i);

        }
    }
}
