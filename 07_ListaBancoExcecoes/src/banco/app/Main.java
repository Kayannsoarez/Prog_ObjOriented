package banco.app;

import banco.excecao.OperacaoInvalidaException;
import banco.modelo.ContaBancaria;
import banco.modelo.ContaCorrente;
import banco.modelo.ContaPoupanca;

// Exercício 2: testa a exceção nas operações de saque e depósito
public class Main {

    public static void main(String[] args) {

        ContaBancaria corrente = new ContaCorrente(1, 100, 2);
        ContaBancaria poupanca = new ContaPoupanca(2, 100, 50);

        System.out.println("| Conta corrente |");
        depositar(corrente, 50);
        depositar(corrente, -10);
        sacar(corrente, 40);
        sacar(corrente, 500);
        corrente.mostrarDados();

        System.out.println("\n| Conta poupança |");
        depositar(poupanca, 0);
        sacar(poupanca, 140);
        sacar(poupanca, 20);
        poupanca.mostrarDados();
    }

    private static void depositar(ContaBancaria conta, double valor) {
        try {
            conta.depositar(valor);
            System.out.printf("Depósito de R$ %.2f realizado.%n", valor);
        } catch (OperacaoInvalidaException e) {
            System.out.println("Exceção: " + e.getMessage());
        }
    }

    private static void sacar(ContaBancaria conta, double valor) {
        try {
            conta.sacar(valor);
            System.out.printf("Saque de R$ %.2f realizado.%n", valor);
        } catch (OperacaoInvalidaException e) {
            System.out.println("Exceção: " + e.getMessage());
        }
    }
}
