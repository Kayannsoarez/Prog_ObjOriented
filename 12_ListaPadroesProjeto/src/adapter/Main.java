package adapter;

public class Main {

    public static void main(String[] args) {
        inserir(new SquarePeg(), "Inserindo a peça quadrada");
        inserir(new RoundPegAdapter(new RoundPeg()), "Inserindo a peça redonda");
    }

    // O cliente: só conhece a interface Peg
    private static void inserir(Peg peg, String mensagem) {
        peg.insert(mensagem);
    }
}
