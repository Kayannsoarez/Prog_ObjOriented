package impostorenda.modelo;

// Exercício 3
public class PFisica extends Contribuinte {

    private String cpf;

    public PFisica(String nome, double rendaBruta, String cpf) {
        super(nome, rendaBruta);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Exercício 4: imposto = renda bruta * alíquota - parcela a deduzir
    @Override
    public double calcularImposto() {
        double renda = getRendaBruta();
        if (renda <= 1400) {
            return 0;
        } else if (renda <= 2100) {
            return renda * 0.10 - 100;
        } else if (renda <= 2800) {
            return renda * 0.15 - 270;
        } else if (renda <= 3600) {
            return renda * 0.25 - 500;
        } else {
            return renda * 0.30 - 700;
        }
    }

    @Override
    public String toString() {
        return "Pessoa Física: " + super.toString() + " | CPF: " + cpf;
    }
}
