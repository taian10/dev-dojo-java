package academy.devdojo.maratonajava.javacore.K_enum.dominio;

public enum TipoPagamento {
    DEBITO{
        @Override
        public double calcularDesc(double valor) {
            return valor * 0.1;
        }
    },CREDITO{
        @Override
        public double calcularDesc(double valor) {
            return valor * 0.05;
        }
    };

    public abstract double calcularDesc(double valor);
}
