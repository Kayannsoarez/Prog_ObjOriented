package impostorenda.modelo;

// Exercício 2: atributos privados e métodos públicos
public class PFisica extends Contribuinte {

    // Exercício 3: o atributo estático pertence à classe, então é o mesmo para todos os
    // objetos e conta quantos já foram criados.
    private static int totalCriados = 0;

    // O final impede que o identificador mude depois de criado
    private final int identificador;
    private String cpf;

    public PFisica(String nome, double rendaBruta, String cpf) {
        super(nome, rendaBruta);
        this.cpf = cpf;
        totalCriados++;
        this.identificador = totalCriados;
    }

    // Exercício 3: não há método set, porque o identificador deve continuar único
    public int getIdentificador() {
        return identificador;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Imposto = renda bruta * alíquota - parcela a deduzir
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
        return "Pessoa Física " + identificador + ": " + super.toString() + " | CPF: " + cpf;
    }
}
