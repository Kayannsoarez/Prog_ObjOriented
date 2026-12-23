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

    // Questão 1a: guardar e retornar o número da conta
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

    // O saldo não tem método set: só muda por saque ou depósito.
    public double getSaldo() {
        return saldo;
    }

    // Questões 1b e 1e: o valor do depósito deve ser positivo.
    // Retorna true se o depósito foi realizado.
    public boolean depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            operacoes.add(new Operacao("Depósito", valor));
            return true;
        }
        return false;
    }

    // Questões 1b e 1e: o valor do saque deve ser positivo e não pode passar do saldo.
    // Retorna true se o saque foi realizado.
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            operacoes.add(new Operacao("Saque", valor));
            return true;
        }
        return false;
    }

    // Questão 1c: extrato de todas as operações
    public String getExtrato() {
        return getExtrato(operacoes.size());
    }

    // Questão 1d: extrato das últimas n operações, da mais antiga para a mais recente.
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
