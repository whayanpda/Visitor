package org.example;

class MagiaCura implements MagiaVisitor {
    private int poderCura;

    public MagiaCura(int poderCura) {
        this.poderCura = poderCura;
    }

    @Override
    public void aplicarNoGuerreiro(Guerreiro guerreiro) {
        guerreiro.setPontosVida(guerreiro.getPontosVida() + poderCura);
    }

    @Override
    public void aplicarNoMago(Mago mago) {
        mago.setPontosVida(mago.getPontosVida() + (poderCura * 2));
    }

    @Override
    public void aplicarNoArqueiro(Arqueiro arqueiro) {
        arqueiro.setPontosVida(arqueiro.getPontosVida() + poderCura);
    }
}
