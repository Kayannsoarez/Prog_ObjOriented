package contabancaria.modelo;

// Exercício 1
public class ContaEspecial extends Conta {

    private double limiteExtra;

    public ContaEspecial(int numero, double saldo, Cliente cliente, double limiteExtra) {
        super(numero, saldo, cliente);
        setLimiteExtra(limiteExtra);
    }

    public double getLimiteExtra() {
        return limiteExtra;
    }

    public void setLimiteExtra(double limiteExtra) {
        if (limiteExtra < 0) {
            throw new IllegalArgumentException("O limite extra não pode ser negativo.");
        }
        this.limiteExtra = limiteExtra;
    }

    // Exercício 1: o valor permitido para saque é o saldo mais o limite extra.
    // Quando o limite é usado, o saldo fica negativo.
    @Override
    public boolean sacar(Saque saque) {
        return saque.getContaOrigem() == this && debitar(saque, getSaldo() + limiteExtra);
    }

    // Exercício 2
    @Override
    public String toString() {
        return super.toString() + String.format(" | Limite extra: R$ %.2f", limiteExtra);
    }
}
