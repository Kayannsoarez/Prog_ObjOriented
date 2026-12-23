package sistemaxpto.modelo;

import java.util.Arrays;

// Exercício 4
public class Sistema {

    // Exercício 6: polimorfismo de inclusão. O vetor é do tipo Conta, mas guarda objetos de
    // qualquer uma das subclasses.
    private Conta[] contas = new Conta[10];
    private int quantidade = 0;

    public void criarContaXPTOBasic(int id) {
        adicionar(new ContaXPTOBasic(id));
    }

    public void criarContaXPTOPlus(int id) {
        adicionar(new ContaXPTOPlus(id));
    }

    public void criarContaXPTOExtreme(int id) {
        adicionar(new ContaXPTOExtreme(id));
    }

    // Exercício 6: polimorfismo de inclusão. A chamada é a mesma para todas as contas, e o
    // Java escolhe, durante a execução, a versão de creditar do tipo real do objeto.
    public void creditar(int id, double valor) {
        buscar(id).creditar(valor);
    }

    // Exercício 6: polimorfismo de inclusão, como em creditar
    public void debitar(int id, double valor) {
        buscar(id).debitar(valor);
    }

    public double consultarSaldo(int id) {
        return buscar(id).getSaldo();
    }

    // Exercício 6: polimorfismo de inclusão. O parâmetro aceita qualquer subclasse de Conta.
    private void adicionar(Conta conta) {
        if (procurar(conta.getId()) != null) {
            throw new IllegalArgumentException("Já existe uma conta com o id " + conta.getId() + ".");
        }
        // Se o vetor estiver cheio, dobra o tamanho
        if (quantidade == contas.length) {
            contas = Arrays.copyOf(contas, 2 * contas.length);
        }
        contas[quantidade] = conta;
        quantidade++;
    }

    // Retorna null se a conta não existir
    private Conta procurar(int id) {
        for (int i = 0; i < quantidade; i++) {
            if (contas[i].getId() == id) {
                return contas[i];
            }
        }
        return null;
    }

    private Conta buscar(int id) {
        Conta conta = procurar(id);
        if (conta == null) {
            throw new IllegalArgumentException("Não existe conta com o id " + id + ".");
        }
        return conta;
    }

    // Exercício 6: polimorfismo de inclusão. Cada conta usa o próprio toString.
    @Override
    public String toString() {
        String texto = "";
        for (int i = 0; i < quantidade; i++) {
            texto += contas[i] + "\n";
        }
        return texto;
    }
}
