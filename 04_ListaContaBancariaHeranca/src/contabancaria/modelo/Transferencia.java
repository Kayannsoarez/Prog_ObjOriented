package contabancaria.modelo;

// Exercício 3
public class Transferencia extends Operacao {

    private Conta contaOrigem;
    private Conta contaDestino;

    public Transferencia(double valor, Conta contaOrigem, Conta contaDestino) {
        super(valor);
        if (contaOrigem == null || contaDestino == null) {
            throw new IllegalArgumentException(
                    "A transferência deve ter uma conta de origem e uma de destino.");
        }
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
    }

    public Conta getContaOrigem() {
        return contaOrigem;
    }

    public Conta getContaDestino() {
        return contaDestino;
    }

    // Exercício 4
    @Override
    public String toString() {
        return "Transferência: " + super.toString() + " | Origem: conta "
                + contaOrigem.getNumero() + " | Destino: conta " + contaDestino.getNumero();
    }
}
