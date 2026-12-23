package agenda.modelo;

import java.util.ArrayList;
import java.util.List;

public class Contato {

    private String nome;
    private String email;
    private List<Telefone> telefones;

    // Todo contato começa com um telefone, porque os telefones não podem ser vazios
    public Contato(String nome, String email, Telefone telefone) {
        setNome(nome);
        setEmail(email);
        this.telefones = new ArrayList<>();
        adicionarTelefone(telefone);
    }

    public String getNome() {
        return nome;
    }

    // Questão 1c: o nome não pode ser vazio
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do contato não pode ser vazio.");
        }
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Retorna uma cópia, para a lista só mudar pelos métodos desta classe
    public List<Telefone> getTelefones() {
        return new ArrayList<>(telefones);
    }

    public void setTelefones(List<Telefone> telefones) {
        if (telefones == null || telefones.isEmpty()) {
            throw new IllegalArgumentException("O contato deve ter pelo menos um telefone.");
        }
        for (Telefone telefone : telefones) {
            if (telefone == null) {
                throw new IllegalArgumentException("O telefone não pode ser vazio.");
            }
        }
        this.telefones = new ArrayList<>(telefones);
    }

    // Questão 1b: um contato pode ter vários telefones
    public void adicionarTelefone(Telefone telefone) {
        if (telefone == null) {
            throw new IllegalArgumentException("O telefone não pode ser vazio.");
        }
        telefones.add(telefone);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | E-mail: " + email + " | Telefones: " + telefones;
    }
}
