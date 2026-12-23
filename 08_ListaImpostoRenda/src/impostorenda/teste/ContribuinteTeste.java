package impostorenda.teste;

import impostorenda.modelo.Contribuinte;
import impostorenda.modelo.PFisica;
import impostorenda.modelo.PJuridica;

// Exercício 5: testa o método calcularImposto de PFisica e de PJuridica
public class ContribuinteTeste {

    public static void main(String[] args) {
        testarPFisica();
        testarPJuridica();
    }

    // Testa o início e o fim de cada faixa da tabela
    private static void testarPFisica() {
        System.out.println("| PFisica |");
        verificarPFisica(0, 0);
        verificarPFisica(1400, 0);
        verificarPFisica(1400.01, 40);
        verificarPFisica(2100, 110);
        verificarPFisica(2100.01, 45);
        verificarPFisica(2800, 150);
        verificarPFisica(2800.01, 200);
        verificarPFisica(3600, 400);
        verificarPFisica(3600.01, 380);
        verificarPFisica(10000, 2300);
    }

    private static void testarPJuridica() {
        System.out.println("\n| PJuridica |");
        verificar(new PJuridica("Teste", 0, "00.000.000/0001-00"), 0);
        verificar(new PJuridica("Teste", 1000, "00.000.000/0001-00"), 100);
        verificar(new PJuridica("Teste", 123456.70, "00.000.000/0001-00"), 12345.67);
    }

    private static void verificarPFisica(double renda, double esperado) {
        verificar(new PFisica("Teste", renda, "000.000.000-00"), esperado);
    }

    // Compara com tolerância de meio centavo, por causa do arredondamento do tipo double
    private static void verificar(Contribuinte contribuinte, double esperado) {
        double imposto = contribuinte.calcularImposto();
        boolean passou = Math.abs(imposto - esperado) < 0.005;
        System.out.printf("%s Renda: R$ %.2f | Imposto: R$ %.2f | Esperado: R$ %.2f%n",
                passou ? "[OK]" : "[FALHOU]", contribuinte.getRendaBruta(), imposto, esperado);
    }
}
