package agenda.app;

import agenda.excecao.ContatoInexistenteException;
import agenda.excecao.LimiteTelefonesException;
import agenda.modelo.Agenda;
import agenda.modelo.Contato;
import agenda.modelo.Telefone;

// Exercício 2: agenda da Lista 04 com tratamento de exceções
public class Main {

    public static void main(String[] args) {

        Agenda agenda = new Agenda("Kayann");
        Contato ana = new Contato("Ana", "ana@example.com", new Telefone("85900000001"));
        agenda.adicionarContato(ana);
        agenda.adicionarContato(
                new Contato("Bruno", "bruno@example.com", new Telefone("85900000002")));

        // Exercício 2a: Ana já tem 1 telefone, então o quarto adicionado passa do limite
        System.out.println("| Exercício 2a: mais de 4 telefones |");
        try {
            for (int i = 1; i <= 4; i++) {
                ana.adicionarTelefone(new Telefone("853000000" + i));
                System.out.println("Telefone adicionado: 853000000" + i);
            }
        } catch (LimiteTelefonesException e) {
            System.out.println("Exceção: " + e.getMessage());
        }

        // Exercício 2b: Bruno existe, mas Carla não
        System.out.println("\n| Exercício 2b: remover um contato que não existe |");
        try {
            agenda.removerContato("Bruno");
            System.out.println("Bruno foi removido da agenda.");
            agenda.removerContato("Carla");
            System.out.println("Carla foi removida da agenda.");
        } catch (ContatoInexistenteException e) {
            System.out.println("Exceção: " + e.getMessage());
        }

        // O programa continua normalmente depois das exceções
        System.out.println("\n" + agenda);
    }
}
