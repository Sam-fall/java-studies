package academy.devdojo.maratonajava.javacore.Kenum.dominio;

public enum TipoPagamento {

    DEBITO(1) {
        @Override
        public double calcularDesconto(double valor) {
            return valor * 0.1;
        }
    },

    CREDITO(2) {
        @Override
        public double calcularDesconto(double valor) {
            return valor * 0.05;
        }
    },

    PIX(3) {
        @Override
        public double calcularDesconto(double valor) {
            return valor * 0.15;
        }
    },

    DINHEIRO(4) {
        @Override
        public double calcularDesconto(double valor) {
            return valor * 0.2;
        }
    };

    public final int VALOR;
    TipoPagamento(int valor) {
        this.VALOR = valor;
    }

    public abstract double calcularDesconto(double valor);
}
