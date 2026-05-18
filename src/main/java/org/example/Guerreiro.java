package org.example;

class Guerreiro implements Personagem {
    private String nome;
    private int pontosVida;
    private int armadura;

    public Guerreiro(String nome, int pontosVida, int armadura) {
        this.nome = nome;
        this.pontosVida = pontosVida;
        this.armadura = armadura;
    }

    public String getNome() { return nome; }
    public int getPontosVida() { return pontosVida; }
    public int getArmadura() { return armadura; }
    public void setPontosVida(int pontosVida) { this.pontosVida = pontosVida; }

    @Override
    public void aceitar(MagiaVisitor magia) {
        magia.aplicarNoGuerreiro(this);
    }
}
