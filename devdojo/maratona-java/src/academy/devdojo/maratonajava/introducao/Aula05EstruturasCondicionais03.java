package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais03 {
    public static void main(String[] args) {
        double salario = 9000;

        String mensagemDoar = "Eu vou doar 500 pro DevDojo";
        String mensagemNaoDoar = "Ainda não tenho condições, mas vou ter!";

        //ternario = (condicao) ? verdadeiro : falso
        String resultado = (salario > 5000  ? "Eu vou doar 500 pro DevDojo" : "Ainda não tenho condições, mas vou ter!");

        boolean possoDoar = salario > 500 ? true : false;

        System.out.println(resultado);
        System.out.println(possoDoar);

    }
}

