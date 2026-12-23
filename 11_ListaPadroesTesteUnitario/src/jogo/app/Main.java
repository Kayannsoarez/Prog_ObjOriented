package jogo.app;

import jogo.excecao.PosicaoLinhaInvalidaException;
import jogo.modelo.Personagem;
import jogo.modelo.Sala;

// Exercícios 4 e 5: simula o personagem andando na sala
public class Main {

    public static void main(String[] args) {

        Sala sala = new Sala(3, 3);
        System.out.println(sala);

        // Exercício 5: a exceção é tratada apenas aqui, no método main
        try {
            Personagem personagem = new Personagem(1, 1, sala);
            System.out.println("Início:         " + personagem);

            personagem.andarFrente();
            System.out.println("andarFrente:    " + personagem);

            personagem.virarDireita();
            System.out.println("virarDireita:   " + personagem);

            personagem.parar();
            System.out.println("parar:          " + personagem);

            personagem.virarEsquerda();
            System.out.println("virarEsquerda:  " + personagem);

            personagem.andarTras();
            System.out.println("andarTras:      " + personagem);

            // A linha 0 não existe
            System.out.print("andarTras:      ");
            personagem.andarTras();
            System.out.println(personagem);
        } catch (PosicaoLinhaInvalidaException e) {
            System.out.println("Exceção: " + e.getMessage());
        }
    }
}
