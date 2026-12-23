package impostorenda.app;

import impostorenda.modelo.PFisica;
import impostorenda.modelo.PJuridica;

public class Main {

    public static void main(String[] args) {

        PFisica ana = new PFisica("Ana", 1200, "000.000.000-01");
        PFisica bruno = new PFisica("Bruno", 2500, "000.000.000-02");
        PJuridica empresa = new PJuridica("Empresa Exemplo", 80000, "00.000.000/0001-00");

        // Exercício 2: as linhas abaixo não compilam, porque um atributo privado só pode ser
        // acessado dentro da própria classe:
        //     ana.cpf = "111.111.111-11";
        //     error: cpf has private access in PFisica
        //     System.out.println(empresa.cnpj);
        //     error: cnpj has private access in PJuridica
        // Fora da classe, o acesso é feito pelos métodos públicos:
        ana.setCpf("111.111.111-11");
        System.out.println("CPF alterado: " + ana.getCpf());
        System.out.println("CNPJ: " + empresa.getCnpj());

        // Exercício 3: cada PFisica recebe um identificador único
        PFisica carla = new PFisica("Carla", 5000, "000.000.000-03");
        System.out.println();
        System.out.println(ana);
        System.out.println(bruno);
        System.out.println(carla);
        System.out.println(empresa);
    }
}
