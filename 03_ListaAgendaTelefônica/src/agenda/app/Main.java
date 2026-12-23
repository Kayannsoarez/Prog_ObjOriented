package agenda.app;

import agenda.modelo.Agenda;
import agenda.modelo.Contato;
import agenda.modelo.Telefone;

public class Main {

    public static void main(String[] args) {

        // Questão 5: agenda com 3 amigos (dados fictícios)
        Agenda agenda = new Agenda("Kayann");

        Contato ana = new Contato("Ana", "ana@example.com", new Telefone("85900000001"));
        ana.adicionarTelefone(new Telefone("8530000001"));
        agenda.adicionarContato(ana);
        agenda.adicionarContato(
                new Contato("Bruno", "bruno@example.com", new Telefone("85900000002")));
        agenda.adicionarContato(
                new Contato("Carla", "carla@example.com", new Telefone("85900000003")));
        System.out.println(agenda);

        // Alterar o nome e o e-mail de um contato
        Contato bruno = agenda.buscarContato("Bruno");
        bruno.setNome("Bruno Lima");
        bruno.setEmail("bruno.lima@example.com");
        System.out.println("Contato alterado: " + bruno);

        // Remover um contato
        if (agenda.removerContato(agenda.buscarContato("Carla"))) {
            System.out.println("Carla foi removida da agenda.\n");
        }
        System.out.println(agenda);

        // Dados inválidos são recusados
        try {
            new Telefone("8590000-000A");
        } catch (IllegalArgumentException e) {
            System.out.println("Telefone recusado: " + e.getMessage());
        }
        try {
            new Contato("", "sem.nome@example.com", new Telefone("85900000004"));
        } catch (IllegalArgumentException e) {
            System.out.println("Contato recusado: " + e.getMessage());
        }
    }
}
