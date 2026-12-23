package banco.modelo;

import java.util.ArrayList;
import java.util.List;

import banco.relatorio.Imprimivel;

public class Banco implements Imprimivel {

    private List<ContaBancaria> contas;

    public Banco() {
        this.contas = new ArrayList<>();
    }

    // Retorna false se já existir uma conta com o mesmo número
    public boolean inserir(ContaBancaria conta) {
        if (procurarConta(conta.getNumero()) != null) {
            return false;
        }
        contas.add(conta);
        return true;
    }

    // Retorna false se a conta não estiver no banco
    public boolean remover(ContaBancaria conta) {
        return contas.remove(conta);
    }

    // Retorna null se a conta não existir
    public ContaBancaria procurarConta(int numero) {
        for (ContaBancaria conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }

    // Exercício 8
    @Override
    public void mostrarDados() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
        }
        for (ContaBancaria conta : contas) {
            conta.mostrarDados();
        }
    }
}
