package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais06 {
    public static void main(String[] args) {
        // Utilizando o switch dado os valores de 1 a 7, imprima se é dia útil ou final de semana
        // considerando 1 como domingo

        byte dia = 7;

        switch (dia) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("dia util");
                break;
            case 7:
                System.out.println("Sabado - fim de semana");
                break;
            default:
                System.out.println("opcao invalida");
                break;
        }


    }
}

