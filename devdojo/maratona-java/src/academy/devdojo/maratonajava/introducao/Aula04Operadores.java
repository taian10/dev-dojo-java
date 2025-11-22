package academy.devdojo.maratonajava.introducao;

public class Aula04Operadores {
    public static void main(String[] args) {
        // + - / *
        int numero01 = 10;
        int numero02 = 20;
        double resultado =  numero01 / (double)numero02;
        System.out.println(resultado);


        // % resto da divisão

        int resto = 21 % 10;
        System.out.println(resto);

        // Operadores lógicos
        // < > (true ou false)
        // <= >= (menor igual ou maior igual)
        // == (igual igual usado para comparar)
        // != (diferente)

        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualVinte = 10 == 20;
        boolean isDezIgualDez = 10 == 10;
        boolean isDezDiferentDez = 10 != 10.0;



        System.out.println("isDezMaiorQueVinte = " + isDezMaiorQueVinte);
        System.out.println("isDezMenorQueVinte = " + isDezMenorQueVinte);
        System.out.println("isDezIgualVinte = " + isDezIgualVinte);
        System.out.println("isDezIgualDez = " + isDezIgualDez);
        System.out.println("isDezDiferentDez = " + isDezDiferentDez);


        // Operadores Lógicos &&(AND),  ||(OR), !(NOT)

        int idade = 35;
        float salario  = 6500f;
        boolean isDentroDaLeiMaiorQueTrinta = idade > 30 && salario >= 4612;
        boolean isDentroDaLeiMenorQueTrinta = idade < 30 && salario >= 3381;

        System.out.println();
        System.out.println("isDentroDaLeiMaiorQueTrinta " + isDentroDaLeiMaiorQueTrinta);
        System.out.println("isDentroDaLeiMenorQueTrinta " + isDentroDaLeiMenorQueTrinta);


        double valorTotalContaCorrente = 340;
        double valorTotalContaPoupanca = 5400;
        float valorPlaystation = 4559.99f;
        boolean isPlaystationCompravel =  valorTotalContaCorrente > valorPlaystation || valorTotalContaPoupanca > valorPlaystation;
        System.out.println("isPlaystationCompravel " + isPlaystationCompravel);


        // = += -= *= /= %=

        double bonus = 1800; // 1800
        //bonus = bonus + 1000;
        bonus += 1000; // 2800
        bonus -= 1000; // 1800
        bonus *= 2; // é o mesmo que (bonus = bonus * 2)
        bonus /= 2;
        bonus %= 2;

        System.out.println(bonus);


        //
        int contador = 0;
        contador +=1; //contador = contador + 1; // contador = 1
        contador++; //contador = 2
        contador--; //contador = 1
        ++contador; //contador = 2
        --contador; //contador = 1
        System.out.println(contador);

        int contador2 = 0;
        System.out.println(++contador2);
        System.out.println(--contador2);
        System.out.println(contador2++);
        System.out.println(contador2);



    }
}
