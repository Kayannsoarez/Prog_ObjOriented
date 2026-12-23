package sistemaxpto.modelo;

// Exercício 1c: todo crédito rende um bônus de 0,2% e todo débito é restituído em 0,2%
public class ContaXPTOExtreme extends Conta {

    private static final double BONUS_CREDITO = 0.002;
    private static final double RESTITUICAO_DEBITO = 0.002;

    public ContaXPTOExtreme(int id) {
        super(id);
    }

    // Exercício 6: polimorfismo de inclusão, por sobrescrita de método
    @Override
    public void creditar(double valor) {
        super.creditar(valor + valor * BONUS_CREDITO);
    }

    // Exercício 6: polimorfismo de inclusão, por sobrescrita de método
    @Override
    public void debitar(double valor) {
        super.debitar(valor - valor * RESTITUICAO_DEBITO);
    }

    // Exercício 6: polimorfismo de inclusão, por sobrescrita de método
    @Override
    public String toString() {
        return "Conta XPTO Extreme | " + super.toString();
    }
}
