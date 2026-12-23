package contabancaria.modelo;

// Uma operação já realizada. Não tem métodos set, para o extrato não poder ser alterado.
public class Operacao {

    private String tipo;
    private double valor;

    public Operacao(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return String.format("%s: R$ %.2f", tipo, valor);
    }
}
