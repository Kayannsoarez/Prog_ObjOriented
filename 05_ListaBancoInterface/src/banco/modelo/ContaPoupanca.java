package banco.modelo;

// Exercício 2: o saldo pode ficar negativo, desde que não ultrapasse o limite
public class ContaPoupanca extends ContaBancaria {

    private double limite;

    public ContaPoupanca(int numero, double saldo, double limite) {
        super(numero, saldo);
        if (limite < 0) {
            throw new IllegalArgumentException("O limite não pode ser negativo.");
        }
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= getSaldo() + limite) {
            setSaldo(getSaldo() - valor);
            return true;
        }
        return false;
    }

    @Override
    public boolean depositar(double valor) {
        if (valor > 0) {
            setSaldo(getSaldo() + valor);
            return true;
        }
        return false;
    }

    // Exercício 4
    @Override
    public void mostrarDados() {
        System.out.printf("Conta Poupança %d | Saldo: R$ %.2f | Limite: R$ %.2f%n",
                getNumero(), getSaldo(), limite);
    }
}
