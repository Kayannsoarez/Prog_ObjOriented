package banco.modelo;

import banco.relatorio.Imprimivel;

// Exercício 1
// Implementa Imprimivel para que o Banco possa mostrar os dados de qualquer conta. Como a
// classe é abstrata, quem escreve o método mostrarDados são as subclasses (exercício 4).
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

    // Os dois métodos retornam true se a operação foi realizada
    public abstract boolean sacar(double valor);

    public abstract boolean depositar(double valor);

    // Exercício 7: transfere o valor desta conta para a conta de destino.
    // Se o depósito for recusado, o saque é desfeito.
    public boolean transferir(double valor, ContaBancaria destino) {
        if (destino == null || destino == this) {
            return false;
        }
        double saldoAnterior = saldo;
        if (!sacar(valor)) {
            return false;
        }
        if (!destino.depositar(valor)) {
            saldo = saldoAnterior;
            return false;
        }
        return true;
    }
}
