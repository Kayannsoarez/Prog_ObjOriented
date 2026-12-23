package agenda.modelo;

import java.util.ArrayList;
import java.util.List;

import agenda.excecao.ContatoInexistenteException;

public class Agenda {

    private String dono;
    private List<Contato> contatos;

    public Agenda(String dono) {
        this.dono = dono;
        this.contatos = new ArrayList<>();
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    // Retorna uma cópia, para a lista só mudar pelos métodos desta classe
    public List<Contato> getContatos() {
        return new ArrayList<>(contatos);
    }

    public void setContatos(List<Contato> contatos) {
        if (contatos == null) {
            throw new IllegalArgumentException("A lista de contatos não pode ser nula.");
        }
        for (Contato contato : contatos) {
            if (contato == null) {
                throw new IllegalArgumentException("O contato não pode ser nulo.");
            }
        }
        this.contatos = new ArrayList<>(contatos);
    }

    public void adicionarContato(Contato contato) {
        if (contato == null) {
            throw new IllegalArgumentException("O contato não pode ser nulo.");
        }
        contatos.add(contato);
    }

    // Procura pelo nome, sem diferenciar maiúsculas de minúsculas.
    // Retorna null se não encontrar.
    public Contato buscarContato(String nome) {
        for (Contato contato : contatos) {
            if (contato.getNome().equalsIgnoreCase(nome)) {
                return contato;
            }
        }
        return null;
    }

    // Exercício 2b: remove o contato com o nome informado
    public void removerContato(String nome) throws ContatoInexistenteException {
        Contato contato = buscarContato(nome);
        if (contato == null) {
            throw new ContatoInexistenteException(nome);
        }
        contatos.remove(contato);
    }

    @Override
    public String toString() {
        String texto = "Agenda de " + dono + " (" + contatos.size() + " contato(s))\n";
        for (Contato contato : contatos) {
            texto += contato + "\n";
        }
        return texto;
    }
}
