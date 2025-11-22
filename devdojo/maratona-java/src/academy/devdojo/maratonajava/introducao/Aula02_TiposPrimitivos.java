package academy.devdojo.maratonajava.introducao;

public class Aula02_TiposPrimitivos {
    public static void main(String[] args) {
        // int, double, float, char, byte, short, long , boolean
        int idade = 1000000000;
        long numeroGrande = 10000000L;
        double salarioDouble = 12000.00;
        float salarioFloat = 10003.99f;
        byte idadeByte = 127;
        short idadeShort = 32000;
        boolean verdadeiro = true;
        boolean falso = false;
        char caractere = 87;
        Integer numeroNull = null;
        var nome2 = "vegeta";

        String nomeLivro = "O Poder do Hábito";


        System.out.println("a idade é " + idade + " anos.");
        System.out.println(falso);
        System.out.println("char " + caractere);
        System.out.println(numeroGrande);

        // String não é um tipo primitivo é um tipo de referência

        System.out.println("O nome do livro é: " + nomeLivro);
        System.out.println(nome2);
    }
}
