package banco.app;

import java.util.Scanner;

import banco.excecao.OperacaoInvalidaException;
import banco.modelo.Banco;
import banco.modelo.ContaBancaria;
import banco.modelo.ContaCorrente;
import banco.modelo.ContaPoupanca;
import banco.relatorio.Relatorio;

// Exercício 2: menu da Lista 06, agora com tratamento da exceção
public class MainBanco {

    private static Scanner sc = new Scanner(System.in);
    private static Banco banco = new Banco();
    private static Relatorio relatorio = new Relatorio();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n## Banco ##");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Selecionar conta");
            System.out.println("3 - Remover conta");
            System.out.println("4 - Gerar relatório");
            System.out.println("5 - Finalizar");
            opcao = lerInteiro("Digite sua opção: ");

            switch (opcao) {
                case 1:
                    criarConta();
                    break;
                case 2:
                    selecionarConta();
                    break;
                case 3:
                    removerConta();
                    break;
                case 4:
                    relatorio.gerarRelatorio(banco);
                    break;
                case 5:
                    System.out.println("Aplicação finalizada.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 5);
        sc.close();
    }

    private static void criarConta() {
        int tipo = lerInteiro("Tipo da conta (1 - Corrente, 2 - Poupança): ");
        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo de conta inválido.");
            return;
        }
        int numero = lerInteiro("Número da conta: ");
        if (banco.procurarConta(numero) != null) {
            System.out.println("Já existe uma conta com esse número.");
            return;
        }
        double saldo = lerValor("Saldo inicial: ");

        ContaBancaria conta;
        if (tipo == 1) {
            conta = new ContaCorrente(numero, saldo, lerValor("Taxa de operação: "));
        } else {
            conta = new ContaPoupanca(numero, saldo, lerValor("Limite: "));
        }
        banco.inserir(conta);
        System.out.println("Conta criada com sucesso.");
    }

    private static void selecionarConta() {
        ContaBancaria conta = banco.procurarConta(lerInteiro("Número da conta: "));
        if (conta == null) {
            System.out.println("Conta inexistente.");
            return;
        }

        String opcao;
        do {
            System.out.println("\n## Conta " + conta.getNumero() + " ##");
            System.out.println("a - Depositar");
            System.out.println("b - Sacar");
            System.out.println("c - Transferir");
            System.out.println("d - Gerar relatório");
            System.out.println("e - Retornar ao menu anterior");
            opcao = lerTexto("Digite sua opção: ").toLowerCase();

            try {
                switch (opcao) {
                    case "a":
                        conta.depositar(lerValor("Valor: "));
                        System.out.println("Depósito realizado com sucesso.");
                        break;
                    case "b":
                        conta.sacar(lerValor("Valor: "));
                        System.out.println("Saque realizado com sucesso.");
                        break;
                    case "c":
                        transferir(conta);
                        break;
                    case "d":
                        relatorio.gerarRelatorio(conta);
                        break;
                    case "e":
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (OperacaoInvalidaException e) {
                System.out.println("Operação recusada: " + e.getMessage());
            }
        } while (!opcao.equals("e"));
    }

    private static void transferir(ContaBancaria origem) throws OperacaoInvalidaException {
        double valor = lerValor("Valor: ");
        ContaBancaria destino = banco.procurarConta(lerInteiro("Número da conta de destino: "));
        if (destino == null) {
            System.out.println("Conta inexistente.");
            return;
        }
        origem.transferir(valor, destino);
        System.out.println("Transferência realizada com sucesso.");
    }

    private static void removerConta() {
        ContaBancaria conta = banco.procurarConta(lerInteiro("Número da conta: "));
        if (conta == null) {
            System.out.println("Conta inexistente.");
            return;
        }
        banco.remover(conta);
        System.out.println("Conta removida com sucesso.");
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine().trim();
    }

    // Repete a pergunta até o usuário digitar um número inteiro
    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }

    // Repete a pergunta até o usuário digitar um valor válido. Aceita vírgula ou ponto.
    private static double lerValor(String mensagem) {
        while (true) {
            try {
                double valor = Double.parseDouble(lerTexto(mensagem).replace(',', '.'));
                if (valor >= 0 && !Double.isInfinite(valor)) {
                    return valor;
                }
                System.out.println("O valor não pode ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Digite um número, como 150 ou 99,90.");
            }
        }
    }
}
