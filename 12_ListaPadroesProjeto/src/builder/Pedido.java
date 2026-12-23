package builder;

import java.util.ArrayList;
import java.util.List;

// Exercício 1: o objeto complexo. Guarda os itens em uma lista, então aceita novas etapas
// sem precisar mudar.
public class Pedido {

    private String nome;
    private List<String> itens;

    public Pedido(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public List<String> getItens() {
        return new ArrayList<>(itens);
    }

    public void adicionarItem(String item) {
        itens.add(item);
    }

    @Override
    public String toString() {
        String texto = nome + ":\n";
        for (String item : itens) {
            texto += "- " + item + "\n";
        }
        return texto;
    }
}
