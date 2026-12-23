package agenda.excecao;

// Exercício 2a: lançada ao tentar passar do número máximo de telefones de um contato
public class LimiteTelefonesException extends Exception {

    public LimiteTelefonesException(String nome, int limite) {
        super("O contato " + nome + " não pode ter mais de " + limite + " telefones.");
    }
}
