package jogo.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import jogo.excecao.PosicaoLinhaInvalidaException;

// Exercício 6: testes do Personagem com JUnit 5
class PersonagemTest {

    // (i) Na linha 1, andar para trás lança a exceção
    @Test
    void andarTrasNaPrimeiraLinhaLancaExcecao() throws PosicaoLinhaInvalidaException {
        Personagem personagem = new Personagem(1, 1);

        assertThrows(PosicaoLinhaInvalidaException.class, () -> personagem.andarTras());
    }

    // (ii) Da linha 1 e coluna 1, andar para frente leva à linha 2 e coluna 1
    @Test
    void andarFrenteMudaApenasALinha() throws PosicaoLinhaInvalidaException {
        Personagem personagem = new Personagem(1, 1);

        personagem.andarFrente();

        assertEquals(2, personagem.getLinha());
        assertEquals(1, personagem.getColuna());
    }
}
