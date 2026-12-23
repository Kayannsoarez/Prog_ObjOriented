package jogo.modelo;

// Exercício 4: sala com linhas de 1 a linhas e colunas de 1 a colunas
public class Sala {

    private int linhas;
    private int colunas;

    public Sala(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
    }

    public int getLinhas() {
        return linhas;
    }

    public void setLinhas(int linhas) {
        this.linhas = linhas;
    }

    public int getColunas() {
        return colunas;
    }

    public void setColunas(int colunas) {
        this.colunas = colunas;
    }

    public boolean temLinha(int linha) {
        return linha >= 1 && linha <= linhas;
    }

    public boolean temColuna(int coluna) {
        return coluna >= 1 && coluna <= colunas;
    }

    @Override
    public String toString() {
        return "Sala de " + linhas + " linhas e " + colunas + " colunas";
    }
}
