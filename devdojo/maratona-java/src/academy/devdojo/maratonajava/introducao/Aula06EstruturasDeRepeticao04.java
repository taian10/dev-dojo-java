package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturasDeRepeticao04 {
    public static void main(String[] args) {
        // dado o valor de um carro descubra quantas vezes ele pode ser parcelado
        // condicao valorParcela > = 1000


        int valorCarro = 50000;

        for (int qtdParcela = 1; qtdParcela <= valorCarro ; qtdParcela++) {
            double valorParcela = valorCarro / qtdParcela;
            if (valorParcela < 1000){
                continue;
            }
            System.out.println("Parcela " + qtdParcela + " R$ " + valorParcela);
        }


    }
}
