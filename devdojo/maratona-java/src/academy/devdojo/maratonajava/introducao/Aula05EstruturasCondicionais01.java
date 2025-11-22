package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais01 {
    public static void main(String[] args) {

//        int idade = 17;
//
//        if (idade >= 18) {
//            System.out.println("autorizado");
//        }
//        System.out.println("nao autorizado");
//    }

        int idade = 17;
        boolean isAutorizadoComprarBebida = idade >= 18;

        // operador de negação !
        if (isAutorizadoComprarBebida != true) {
            System.out.println("autorizado");
        } else {
            System.out.println("nao autorizado");
        }

        if(!isAutorizadoComprarBebida) {
            System.out.println("nao autorizado");
        }

    }
}
