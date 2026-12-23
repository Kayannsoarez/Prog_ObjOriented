package sistemaxpto.app;

import sistemaxpto.modelo.Sistema;

// Exercício 5: teste da classe Sistema
public class Main {

    public static void main(String[] args) {

        Sistema s = new Sistema();
        s.criarContaXPTOBasic(1);
        s.criarContaXPTOPlus(2);
        s.criarContaXPTOExtreme(3);

        for (int i = 1; i <= 3; i++) s.creditar(i, 1000);

        for (int i = 1; i <= 3; i++) s.debitar(i, 10);

        System.out.println(s);

        // Todas as igualdades devem ser verdadeiras
        System.out.println("Saldo da conta 1 é 990?    " + (s.consultarSaldo(1) == 990));
        System.out.println("Saldo da conta 2 é 995?    " + (s.consultarSaldo(2) == 995));
        System.out.println("Saldo da conta 3 é 992.02? " + (s.consultarSaldo(3) == 992.02));
    }
}
