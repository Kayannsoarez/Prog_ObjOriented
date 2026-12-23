package agenda.app;

import java.util.Arrays;
import java.util.Scanner;

// Exercício 1: preenche um vetor de 10 posições com valores informados pelo usuário
public class PreencherVetor {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int[] vetor = new int[10];
        boolean[] preenchida = new boolean[10];
        int total = 0;

        System.out.println("Preencha as 10 posições do vetor (de 0 a 9).");
        while (total < vetor.length) {
            int valor = lerInteiro("\nValor: ");
            int posicao = lerInteiro("Posição: ");
            try {
                vetor[posicao] = valor;
                // Uma posição repetida tem o valor substituído, mas não é contada de novo
                if (!preenchida[posicao]) {
                    preenchida[posicao] = true;
                    total++;
                }
                System.out.println("Posições preenchidas: " + total + " de " + vetor.length);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("A posição " + posicao + " não existe. Informe uma de 0 a 9.");
            }
        }

        System.out.println("\nVetor: " + Arrays.toString(vetor));
        sc.close();
    }

    // Repete a pergunta até o usuário digitar um número inteiro
    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }
}
