package banco.app;

import banco.modelo.ContaBancaria;
import banco.modelo.ContaCorrente;
import banco.modelo.ContaPoupanca;
import banco.relatorio.Relatorio;

// Exercício 6
public class Main {

    public static void main(String[] args) {

        ContaBancaria corrente = new ContaCorrente(1, 0, 2);
        ContaBancaria poupanca = new ContaPoupanca(2, 0, 100);
        Relatorio relatorio = new Relatorio();

        System.out.println("| Depois de depositar R$ 200,00 em cada conta |");
        corrente.depositar(200);
        poupanca.depositar(200);
        relatorio.gerarRelatorio(corrente);
        relatorio.gerarRelatorio(poupanca);

        // O saque da poupança é maior que o saldo e usa parte do limite
        System.out.println("\n| Depois de sacar R$ 50,00 da corrente e R$ 250,00 da poupança |");
        corrente.sacar(50);
        poupanca.sacar(250);
        relatorio.gerarRelatorio(corrente);
        relatorio.gerarRelatorio(poupanca);

        // Exercício 7
        System.out.println("\n| Depois de transferir R$ 100,00 da corrente para a poupança |");
        corrente.transferir(100, poupanca);
        relatorio.gerarRelatorio(corrente);
        relatorio.gerarRelatorio(poupanca);
    }
}
