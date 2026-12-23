package impostorenda.app;

import java.util.ArrayList;
import java.util.List;

import impostorenda.modelo.Contribuinte;
import impostorenda.modelo.PFisica;
import impostorenda.modelo.PJuridica;

// Exercício 4: calcula o imposto de uma coleção de contribuintes (dados fictícios)
public class Main {

    public static void main(String[] args) {

        List<Contribuinte> contribuintes = new ArrayList<>();
        contribuintes.add(new PFisica("Ana", 1200, "000.000.000-01"));
        contribuintes.add(new PFisica("Bruno", 2500, "000.000.000-02"));
        contribuintes.add(new PFisica("Carla", 5000, "000.000.000-03"));
        contribuintes.add(new PJuridica("Empresa Exemplo", 80000, "00.000.000/0001-00"));

        // Polimorfismo: a mesma chamada executa o cálculo de cada tipo de contribuinte
        double total = 0;
        for (Contribuinte contribuinte : contribuintes) {
            double imposto = contribuinte.calcularImposto();
            total += imposto;
            System.out.println(contribuinte);
            System.out.printf("    Imposto: R$ %.2f%n", imposto);
        }
        System.out.printf("%nTotal de impostos: R$ %.2f%n", total);
    }
}
