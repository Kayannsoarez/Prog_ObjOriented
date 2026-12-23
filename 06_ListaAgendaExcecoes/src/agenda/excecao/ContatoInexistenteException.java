package agenda.excecao;

// Exercício 2b: lançada ao tentar remover um contato que não está na agenda
public class ContatoInexistenteException extends Exception {

    public ContatoInexistenteException(String nome) {
        super("O contato " + nome + " não existe na agenda.");
    }
}
