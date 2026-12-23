package banco.modelo;

import banco.excecao.OperacaoInvalidaException;

// A taxa de operação é descontada em todo saque e depósito, e o saldo nunca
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
    public void sacar(double valor) throws OperacaoInvalidaException {
        verificarValor(valor);
        if (valor + taxaDeOperacao > getSaldo()) {
            throw new OperacaoInvalidaException(String.format(
                    "Saldo insuficiente para sacar R$ %.2f mais a taxa de R$ %.2f. Saldo: R$ %.2f.",
                    valor, taxaDeOperacao, getSaldo()));
        }
        setSaldo(getSaldo() - valor - taxaDeOperacao);
    }

    // O depósito é recusado se não for suficiente para pagar a taxa
    @Override
    public void depositar(double valor) throws OperacaoInvalidaException {
        verificarValor(valor);
        if (getSaldo() + valor < taxaDeOperacao) {
            throw new OperacaoInvalidaException(String.format(
                    "O depósito de R$ %.2f não cobre a taxa de R$ %.2f.", valor, taxaDeOperacao));
        }
        setSaldo(getSaldo() + valor - taxaDeOperacao);
    }

    @Override
    public void mostrarDados() {
        System.out.printf("Conta Corrente %d | Saldo: R$ %.2f | Taxa de operação: R$ %.2f%n",
                getNumero(), getSaldo(), taxaDeOperacao);
    }
}
