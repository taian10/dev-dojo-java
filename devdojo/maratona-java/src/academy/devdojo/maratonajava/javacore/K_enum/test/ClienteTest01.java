package academy.devdojo.maratonajava.javacore.K_enum.test;

import academy.devdojo.maratonajava.javacore.K_enum.dominio.Cliente;
import academy.devdojo.maratonajava.javacore.K_enum.dominio.TipoCliente;
import academy.devdojo.maratonajava.javacore.K_enum.dominio.TipoPagamento;

public class ClienteTest01 {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Taian", TipoCliente.PESSOA_FISICA, TipoPagamento.CREDITO);
        Cliente cliente2 = new Cliente("Neide", TipoCliente.PESSOA_JURIDICA, TipoPagamento.DEBITO);

        System.out.println(cliente1);
        System.out.println(cliente2);

        System.out.println(TipoPagamento.DEBITO.calcularDesc(100));
        System.out.println(TipoPagamento.CREDITO.calcularDesc(100));
//        TipoCliente tipoCliente = TipoCliente.valueOf("PESSOA_FISICA");
//        System.out.println(tipoCliente.getNomeRelatorio());
        TipoCliente tipoCliente2 = TipoCliente.tipoClientePorNomeRelatorio("Pessoa Fisica");
        System.out.println(tipoCliente2);


    }
}
