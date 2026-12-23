package jogo.modelo;

import jogo.excecao.PosicaoLinhaInvalidaException;

// Exercício 4
public class Personagem {

    private Sala sala;
    private int linha = 1;
    private int coluna = 1;

    // Sem uma sala informada, usa uma de 10 linhas e 10 colunas
    public Personagem(int linha, int coluna) throws PosicaoLinhaInvalidaException {
        this(linha, coluna, new Sala(10, 10));
    }

    public Personagem(int linha, int coluna, Sala sala) throws PosicaoLinhaInvalidaException {
        this.sala = sala;
        setLinha(linha);
        setColuna(coluna);
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public int getLinha() {
        return linha;
    }

    // Exercício 5: lança a exceção se a linha não existir na sala
    public void setLinha(int linha) throws PosicaoLinhaInvalidaException {
        if (!sala.temLinha(linha)) {
            throw new PosicaoLinhaInvalidaException();
        }
        this.linha = linha;
    }

    public int getColuna() {
        return coluna;
    }

    // O exercício 5 pede exceção apenas para as linhas. Se a coluna não existir na sala, o
    // personagem fica onde está.
    public void setColuna(int coluna) {
        if (sala.temColuna(coluna)) {
            this.coluna = coluna;
        }
    }

    public void andarFrente() throws PosicaoLinhaInvalidaException {
        setLinha(linha + 1);
    }

    public void andarTras() throws PosicaoLinhaInvalidaException {
        setLinha(linha - 1);
    }

    // O personagem não se move
    public void parar() {

    }

    public void virarDireita() {
        setColuna(coluna + 1);
    }

    public void virarEsquerda() {
        setColuna(coluna - 1);
    }

    @Override
    public String toString() {
        return "Personagem na linha " + linha + " e coluna " + coluna;
    }
}
