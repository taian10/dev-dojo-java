package academy.devdojo.maratonajava.javacore.A_introducaoclasses.test;

import academy.devdojo.maratonajava.javacore.A_introducaoclasses.domain.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        carro01.nome = "Palio";
        carro01.modelo = "hatch";
        carro01.ano = 2023;

        Carro carro02 = new Carro();
        carro02.nome = "Prisma";
        carro02.modelo = "sedan";
        carro02.ano = 2020;

        //carro01 = carro02;  // carro01 recebe os valores do carro02


        System.out.println("Carro1: " + carro01.nome + ", " + carro01.modelo + ", " + carro01.ano );
        System.out.println("Carro2: " + carro02.nome + ", " + carro02.modelo + ", " + carro02.ano );

    }
}
