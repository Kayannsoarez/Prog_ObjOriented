package sistemaxpto.modelo;

// Exercício 1: o que é comum a todas as contas da XPTO
public abstract class Conta {

    private int id;
    private double saldo;

    public Conta(int id) {
        this.id = id;
        this.saldo = 0;
    }

    public int getId() {
        return id;
    }

    public double getSaldo() {
        return saldo;
    }

    public void creditar(double valor) {
        if (!(valor > 0)) {
            throw new IllegalArgumentException("O valor do crédito deve ser positivo.");
        }
        saldo += valor;
    }

    public void debitar(double valor) {
        if (!(valor > 0)) {
            throw new IllegalArgumentException("O valor do débito deve ser positivo.");
        }
        if (valor > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente na conta " + id + ".");
        }
        saldo -= valor;
    }

    @Override
    public String toString() {
        return String.format("Id: %d | Saldo: R$ %.2f", id, saldo);
    }
}
