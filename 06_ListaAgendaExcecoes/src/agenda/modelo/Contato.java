package agenda.modelo;

import java.util.ArrayList;
import java.util.List;

import agenda.excecao.LimiteTelefonesException;

public class Contato {

    public static final int LIMITE_TELEFONES = 4;

    private String nome;
    private String email;
    private List<Telefone> telefones;

    // Todo contato começa com um telefone, porque os telefones não podem ser vazios
    public Contato(String nome, String email, Telefone telefone) {
        setNome(nome);
        setEmail(email);
        if (telefone == null) {
            throw new IllegalArgumentException("O telefone não pode ser vazio.");
        }
        this.telefones = new ArrayList<>();
        this.telefones.add(telefone);
    }

    public String getNome() {
        return nome;
    }

    // O nome não pode ser vazio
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

    public void setTelefones(List<Telefone> telefones) throws LimiteTelefonesException {
        if (telefones == null || telefones.isEmpty()) {
            throw new IllegalArgumentException("O contato deve ter pelo menos um telefone.");
        }
        for (Telefone telefone : telefones) {
            if (telefone == null) {
                throw new IllegalArgumentException("O telefone não pode ser vazio.");
            }
        }
        if (telefones.size() > LIMITE_TELEFONES) {
            throw new LimiteTelefonesException(nome, LIMITE_TELEFONES);
        }
        this.telefones = new ArrayList<>(telefones);
    }

    // Exercício 2a: um contato pode ter no máximo 4 telefones
    public void adicionarTelefone(Telefone telefone) throws LimiteTelefonesException {
        if (telefone == null) {
            throw new IllegalArgumentException("O telefone não pode ser vazio.");
        }
        if (telefones.size() >= LIMITE_TELEFONES) {
            throw new LimiteTelefonesException(nome, LIMITE_TELEFONES);
        }
        telefones.add(telefone);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | E-mail: " + email + " | Telefones: " + telefones;
    }
}
