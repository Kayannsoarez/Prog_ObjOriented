package contabancaria.app;

import contabancaria.modelo.Cliente;
import contabancaria.modelo.Conta;
import contabancaria.modelo.ContaEspecial;
import contabancaria.modelo.Operacao;
import contabancaria.modelo.Saque;
import contabancaria.modelo.Transferencia;

// Exercício 9: testa cada modificação feita no projeto
public class Teste {

    public static void main(String[] args) {

        Conta conta = new Conta(11, 100, new Cliente(1, "Kayann"));
        ContaEspecial especial = new ContaEspecial(22, 100, new Cliente(2, "Ana"), 50);

        System.out.println("| Exercício 1: ContaEspecial |");
        verificar("Saque de R$ 150 (saldo 100 + limite 50)",
                especial.sacar(new Saque(150, especial)) && especial.getSaldo() == -50);
        verificar("Saque de R$ 1 recusado, com o limite esgotado",
                !especial.sacar(new Saque(1, especial)) && especial.getSaldo() == -50);

        System.out.println("\n| Exercício 2: toString de ContaEspecial |");
        System.out.println(especial);

        System.out.println("\n| Exercício 3: Transferencia |");
        Transferencia transferencia = new Transferencia(80, conta, especial);
        verificar("É uma Operacao, com conta de origem e de destino",
                transferencia instanceof Operacao
                        && transferencia.getContaOrigem() == conta
                        && transferencia.getContaDestino() == especial);

        System.out.println("\n| Exercício 4: toString de Transferencia |");
        System.out.println(transferencia);

        System.out.println("\n| Exercício 5: depositar recebe uma Transferencia |");
        verificar("R$ 80 saem da conta 11 e entram na conta 22",
                especial.depositar(transferencia)
                        && conta.getSaldo() == 20 && especial.getSaldo() == 30);
        verificar("Transferência maior que o saldo da origem recusada",
                !especial.depositar(new Transferencia(500, conta, especial))
                        && conta.getSaldo() == 20 && especial.getSaldo() == 30);
        verificar("Transferência para outra conta recusada",
                !conta.depositar(new Transferencia(10, conta, especial)));

        System.out.println("\n| Exercício 6: Saque |");
        Saque saque = new Saque(15, conta);
        verificar("É uma Operacao, com conta de origem",
                saque instanceof Operacao && saque.getContaOrigem() == conta);
        System.out.println(saque);

        System.out.println("\n| Exercício 7: sacar recebe um Saque |");
        verificar("Saque de R$ 15", conta.sacar(saque) && conta.getSaldo() == 5);
        verificar("Saque maior que o saldo recusado (conta sem limite extra)",
                !conta.sacar(new Saque(6, conta)) && conta.getSaldo() == 5);
        verificar("Saque com valor negativo recusado", !conta.sacar(new Saque(-10, conta)));
        verificar("Saque de outra conta recusado", !conta.sacar(new Saque(1, especial)));

        System.out.println("\n| Exercício 8: Operacao abstrata |");
        System.out.println("O extrato guarda saques e transferências na mesma lista:");
        System.out.println(conta);
        System.out.print(conta.getExtrato());
        System.out.println(especial);
        System.out.print(especial.getExtrato());
    }

    private static void verificar(String descricao, boolean passou) {
        System.out.println((passou ? "[OK] " : "[FALHOU] ") + descricao);
    }
}
