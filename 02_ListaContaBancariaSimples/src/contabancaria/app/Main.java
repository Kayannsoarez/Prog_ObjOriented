package contabancaria.app;

import contabancaria.modelo.Cliente;
import contabancaria.modelo.Conta;

public class Main {

    public static void main(String[] args) {

        // Questão 2: conta com saldo inicial de R$ 100,00
        Conta conta = new Conta(11, 100, new Cliente(1, "Kayann"));
        System.out.println(conta);

        System.out.println("\n| Operações |");
        depositar(conta, 50);
        depositar(conta, 200);
        depositar(conta, 1);
        sacar(conta, 350);
        // Este saque falha: só resta R$ 1,00 na conta.
        sacar(conta, 10);

        System.out.println("\n| Extrato completo |");
        System.out.print(conta.getExtrato());

        System.out.println("\n| Últimas 2 operações |");
        System.out.print(conta.getExtrato(2));

        // Resposta da questão 2: 100 + 50 + 200 + 1 - 350 = R$ 1,00
        System.out.printf("%nValor que restou na conta: R$ %.2f%n", conta.getSaldo());
    }

    // Faz o depósito e informa ao usuário se deu certo
    private static void depositar(Conta conta, double valor) {
        if (conta.depositar(valor)) {
            System.out.printf("Depósito de R$ %.2f realizado. Saldo: R$ %.2f%n",
                    valor, conta.getSaldo());
        } else {
            System.out.printf("Falha no depósito de R$ %.2f: o valor deve ser positivo.%n", valor);
        }
    }

    // Faz o saque e informa ao usuário se deu certo
    private static void sacar(Conta conta, double valor) {
        if (conta.sacar(valor)) {
            System.out.printf("Saque de R$ %.2f realizado. Saldo: R$ %.2f%n",
                    valor, conta.getSaldo());
        } else {
            System.out.printf("Falha no saque de R$ %.2f: valor inválido ou saldo insuficiente. "
                    + "Saldo: R$ %.2f%n", valor, conta.getSaldo());
        }
    }
}
