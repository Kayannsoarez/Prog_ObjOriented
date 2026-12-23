package contabancaria.modelo;

// Exercício 8: a classe passa a ser abstrata, porque toda operação agora é um Saque ou uma
// Transferencia. O atributo tipo saiu, porque a própria subclasse já indica o tipo.
public abstract class Operacao {

    private double valor;

    public Operacao(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return String.format("R$ %.2f", valor);
    }
}
