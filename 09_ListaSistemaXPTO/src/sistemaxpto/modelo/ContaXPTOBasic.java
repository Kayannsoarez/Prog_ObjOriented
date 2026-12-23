package sistemaxpto.modelo;

// Exercício 1a: conta sem benefícios. Usa creditar e debitar como estão em Conta.
public class ContaXPTOBasic extends Conta {

    public ContaXPTOBasic(int id) {
        super(id);
    }

    // Exercício 6: polimorfismo de inclusão, por sobrescrita de método
    @Override
    public String toString() {
        return "Conta XPTO Basic | " + super.toString();
    }
}
