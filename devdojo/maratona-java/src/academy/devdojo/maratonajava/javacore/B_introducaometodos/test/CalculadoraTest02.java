package academy.devdojo.maratonajava.javacore.B_introducaometodos.test;

import academy.devdojo.maratonajava.javacore.B_introducaometodos.dominio.Calculadora;

public class CalculadoraTest02 {
    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();

        calculadora.subtraiDoisNumeros(10,5);

        // os dois valores passados 10 e 3 são argumentos
        calculadora.multiplicaDoisNumeros(10, 20);
    }
}
