package contabancaria.modelo;

// Exercício 6
public class Saque extends Operacao {

    private Conta contaOrigem;

    public Saque(double valor, Conta contaOrigem) {
        super(valor);
        if (contaOrigem == null) {
            throw new IllegalArgumentException("O saque deve ter uma conta de origem.");
        }
        this.contaOrigem = contaOrigem;
    }

    public Conta getContaOrigem() {
        return contaOrigem;
    }

    @Override
    public String toString() {
        return "Saque: " + super.toString() + " | Origem: conta " + contaOrigem.getNumero();
    }
}
