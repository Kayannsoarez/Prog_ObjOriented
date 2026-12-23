package banco.modelo;

import banco.excecao.OperacaoInvalidaException;
import banco.relatorio.Imprimivel;

// Implementa Imprimivel para que o Banco possa mostrar os dados de qualquer conta. Como a
// classe é abstrata, quem escreve o método mostrarDados são as subclasses.
public abstract class ContaBancaria implements Imprimivel {

    private int numero;
    private double saldo;

    public ContaBancaria(int numero, double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("O saldo inicial não pode ser negativo.");
        }
        this.numero = numero;
        this.saldo = saldo;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    // Só as subclasses podem alterar o saldo, por saque ou depósito
    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Exercício 2: os dois métodos lançam a exceção se a operação não puder ser realizada
    public abstract void sacar(double valor) throws OperacaoInvalidaException;

    public abstract void depositar(double valor) throws OperacaoInvalidaException;

    // Transfere o valor desta conta para a conta de destino. Se o depósito falhar, o saque
    // é desfeito e a exceção é lançada de novo, para quem chamou o método.
    public void transferir(double valor, ContaBancaria destino)
            throws OperacaoInvalidaException {
        if (destino == null || destino == this) {
            throw new OperacaoInvalidaException("A conta de destino deve ser outra conta.");
        }
        double saldoAnterior = saldo;
        sacar(valor);
        try {
            destino.depositar(valor);
        } catch (OperacaoInvalidaException e) {
            saldo = saldoAnterior;
            throw e;
        }
    }

    // Verificação comum ao saque e ao depósito de todas as contas
    protected void verificarValor(double valor) throws OperacaoInvalidaException {
        if (!(valor > 0)) {
            throw new OperacaoInvalidaException("O valor deve ser positivo.");
        }
    }
}
