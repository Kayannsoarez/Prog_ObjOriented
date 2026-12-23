package contabancaria.modelo;

import java.util.ArrayList;
import java.util.List;

public class Conta {

    private int numero;
    private double saldo;
    private Cliente cliente;
    private List<Operacao> operacoes;

    public Conta(int numero, double saldo, Cliente cliente) {
        this.numero = numero;
        this.saldo = saldo;
        this.cliente = cliente;
        this.operacoes = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    // O saldo não tem método set: só muda por saque ou transferência.
    public double getSaldo() {
        return saldo;
    }

    // Exercício 5: o depósito é feito por uma transferência, que tira o valor da conta de
    // origem e o coloca nesta conta. Retorna true se a transferência foi realizada.
    public boolean depositar(Transferencia transferencia) {
        Conta origem = transferencia.getContaOrigem();
        if (transferencia.getContaDestino() != this || origem == this) {
            return false;
        }
        if (!origem.debitar(transferencia, origem.saldo)) {
            return false;
        }
        saldo += transferencia.getValor();
        operacoes.add(transferencia);
        return true;
    }

    // Exercício 7: o saque deve ser desta conta e não pode passar do saldo.
    // Retorna true se o saque foi realizado.
    public boolean sacar(Saque saque) {
        return saque.getContaOrigem() == this && debitar(saque, saldo);
    }

    // Tira o valor da conta e registra a operação, se o valor for positivo e não passar
    // do valor disponível.
    protected boolean debitar(Operacao operacao, double disponivel) {
        double valor = operacao.getValor();
        if (valor > 0 && valor <= disponivel) {
            saldo -= valor;
            operacoes.add(operacao);
            return true;
        }
        return false;
    }

    // Extrato de todas as operações
    public String getExtrato() {
        return getExtrato(operacoes.size());
    }

    // Extrato das últimas n operações, da mais antiga para a mais recente.
    // Se n for maior que o total, retorna todas.
    public String getExtrato(int n) {
        if (operacoes.isEmpty()) {
            return "Nenhuma operação realizada.\n";
        }
        if (n <= 0) {
            return "O número de operações deve ser positivo.\n";
        }
        String extrato = "";
        int inicio = Math.max(0, operacoes.size() - n);
        for (int i = inicio; i < operacoes.size(); i++) {
            extrato += operacoes.get(i) + "\n";
        }
        return extrato;
    }

    @Override
    public String toString() {
        return String.format("Conta %d | Cliente: %s | Saldo: R$ %.2f",
                numero, cliente.getNome(), saldo);
    }
}
