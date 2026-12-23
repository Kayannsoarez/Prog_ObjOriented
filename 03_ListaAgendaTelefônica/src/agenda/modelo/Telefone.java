package agenda.modelo;

public class Telefone {

    private String numero;

    public Telefone(String numero) {
        setNumero(numero);
    }

    public String getNumero() {
        return numero;
    }

    // Questões 1c e 1d: o telefone não pode ser vazio e só pode ter dígitos
    public void setNumero(String numero) {
        if (numero == null || !numero.matches("[0-9]+")) {
            throw new IllegalArgumentException(
                    "O telefone não pode ser vazio e deve ter apenas dígitos.");
        }
        this.numero = numero;
    }

    @Override
    public String toString() {
        return numero;
    }
}
