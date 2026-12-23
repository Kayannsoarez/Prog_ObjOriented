package impostorenda.modelo;

// Exercício 2: atributos privados e métodos públicos
public class PJuridica extends Contribuinte {

    private String cnpj;

    public PJuridica(String nome, double rendaBruta, String cnpj) {
        super(nome, rendaBruta);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    // O imposto é de 10% da renda bruta
    @Override
    public double calcularImposto() {
        return getRendaBruta() * 0.10;
    }

    @Override
    public String toString() {
        return "Pessoa Jurídica: " + super.toString() + " | CNPJ: " + cnpj;
    }
}
