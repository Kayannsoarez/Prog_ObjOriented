package impostorenda.modelo;

// Exercício 1
public abstract class Contribuinte {

    private String nome;
    private double rendaBruta;

    public Contribuinte(String nome, double rendaBruta) {
        this.nome = nome;
        setRendaBruta(rendaBruta);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getRendaBruta() {
        return rendaBruta;
    }

    public void setRendaBruta(double rendaBruta) {
        if (rendaBruta < 0) {
            throw new IllegalArgumentException("A renda bruta não pode ser negativa.");
        }
        this.rendaBruta = rendaBruta;
    }

    // Exercício 2: por ser abstrato, deve ser implementado nas subclasses
    public abstract double calcularImposto();

    @Override
    public String toString() {
        return String.format("%s | Renda bruta: R$ %.2f", nome, rendaBruta);
    }
}
