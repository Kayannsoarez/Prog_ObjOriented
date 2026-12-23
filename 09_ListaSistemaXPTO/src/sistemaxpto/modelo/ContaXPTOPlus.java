package sistemaxpto.modelo;

// Exercício 1b: todo crédito rende um bônus de 0,5%
public class ContaXPTOPlus extends Conta {

    private static final double BONUS_CREDITO = 0.005;

    public ContaXPTOPlus(int id) {
        super(id);
    }

    // Exercício 6: polimorfismo de inclusão, por sobrescrita de método
    @Override
    public void creditar(double valor) {
        super.creditar(valor + valor * BONUS_CREDITO);
    }

    // Exercício 6: polimorfismo de inclusão, por sobrescrita de método
    @Override
    public String toString() {
        return "Conta XPTO Plus | " + super.toString();
    }
}
