package org.example;

class Arqueiro implements Personagem {
    private String nome;
    private int pontosVida;
    private int esquivaPercentual;

    public Arqueiro(String nome, int pontosVida, int esquivaPercentual) {
        this.nome = nome;
        this.pontosVida = pontosVida;
        this.esquivaPercentual = esquivaPercentual;
    }

    public String getNome() { return nome; }
    public int getPontosVida() { return pontosVida; }
    public int getEsquivaPercentual() { return esquivaPercentual; }
    public void setPontosVida(int pontosVida) { this.pontosVida = pontosVida; }

    @Override
    public void aceitar(MagiaVisitor magia) {
        magia.aplicarNoArqueiro(this);
    }
}
