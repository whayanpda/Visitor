package org.example;

class Mago implements Personagem {
    private String nome;
    private int pontosVida;
    private int escudoMagico;

    public Mago(String nome, int pontosVida, int escudoMagico) {
        this.nome = nome;
        this.pontosVida = pontosVida;
        this.escudoMagico = escudoMagico;
    }

    public String getNome() { return nome; }
    public int getPontosVida() { return pontosVida; }
    public int getEscudoMagico() { return escudoMagico; }
    public void setPontosVida(int pontosVida) { this.pontosVida = pontosVida; }

    @Override
    public void aceitar(MagiaVisitor magia) {
        magia.aplicarNoMago(this);
    }
}