package banco.excecao;

// Exercício 2: lançada quando um saque ou um depósito não pode ser realizado
public class OperacaoInvalidaException extends Exception {

    public OperacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
