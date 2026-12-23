package observador;

// Exercício 2: demonstração do padrão Observador
public class Main {

    public static void main(String[] args) {
        Subject subject = new Subject();
        subject.addObserver(s -> System.out.println("Observador 1 foi notificado."));
        subject.addObserver(s -> System.out.println("Observador 2 foi notificado."));
        subject.notifyObservers();
    }
}
