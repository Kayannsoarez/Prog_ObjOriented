package banco.modelo;

// Exercício 2: a taxa de operação é descontada em todo saque e depósito, e o saldo nunca
// pode ficar negativo.
public class ContaCorrente extends ContaBancaria {

    private double taxaDeOperacao;

    public ContaCorrente(int numero, double saldo, double taxaDeOperacao) {
        super(numero, saldo);
        if (taxaDeOperacao < 0) {
            throw new IllegalArgumentException("A taxa de operação não pode ser negativa.");
        }
        this.taxaDeOperacao = taxaDeOperacao;
    }

    public double getTaxaDeOperacao() {
        return taxaDeOperacao;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && valor + taxaDeOperacao <= getSaldo()) {
            setSaldo(getSaldo() - valor - taxaDeOperacao);
            return true;
        }
        return false;
    }

    // O depósito é recusado se não for suficiente para pagar a taxa
    @Override
    public boolean depositar(double valor) {
        if (valor > 0 && getSaldo() + valor >= taxaDeOperacao) {
            setSaldo(getSaldo() + valor - taxaDeOperacao);
            return true;
        }
        return false;
    }

    // Exercício 4
    @Override
    public void mostrarDados() {
        System.out.printf("Conta Corrente %d | Saldo: R$ %.2f | Taxa de operação: R$ %.2f%n",
                getNumero(), getSaldo(), taxaDeOperacao);
    }
}
