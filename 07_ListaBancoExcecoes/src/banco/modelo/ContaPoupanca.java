package banco.modelo;

import banco.excecao.OperacaoInvalidaException;

// O saldo pode ficar negativo, desde que não ultrapasse o limite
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
    public void sacar(double valor) throws OperacaoInvalidaException {
        verificarValor(valor);
        if (valor > getSaldo() + limite) {
            throw new OperacaoInvalidaException(String.format(
                    "O saque de R$ %.2f ultrapassa o limite. Disponível: R$ %.2f.",
                    valor, getSaldo() + limite));
        }
        setSaldo(getSaldo() - valor);
    }

    @Override
    public void depositar(double valor) throws OperacaoInvalidaException {
        verificarValor(valor);
        setSaldo(getSaldo() + valor);
    }

    @Override
    public void mostrarDados() {
        System.out.printf("Conta Poupança %d | Saldo: R$ %.2f | Limite: R$ %.2f%n",
                getNumero(), getSaldo(), limite);
    }
}
