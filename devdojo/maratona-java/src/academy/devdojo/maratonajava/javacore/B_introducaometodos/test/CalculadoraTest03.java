package academy.devdojo.maratonajava.javacore.B_introducaometodos.test;

import academy.devdojo.maratonajava.javacore.B_introducaometodos.dominio.Calculadora;

public class CalculadoraTest03 {
    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();

        System.out.println(calculadora.divideDoisNumeros(20,2));

        System.out.println("------------------");

        calculadora.imprimeDivisaoDoisNumeros(86,0);
    }
}
