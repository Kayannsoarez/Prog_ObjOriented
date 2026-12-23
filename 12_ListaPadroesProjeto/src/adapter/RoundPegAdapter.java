package adapter;

// Exercício 4: padrão Adapter. Permite usar uma RoundPeg como se fosse uma Peg, traduzindo
// a chamada de insert para insertIntoHole.
public class RoundPegAdapter implements Peg {

    private RoundPeg roundPeg;

    public RoundPegAdapter(RoundPeg roundPeg) {
        this.roundPeg = roundPeg;
    }

    @Override
    public void insert(String str) {
        roundPeg.insertIntoHole(str);
    }
}
