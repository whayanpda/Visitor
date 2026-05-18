package org.example;

class MagiaFogo implements MagiaVisitor {
    private int danoBase;

    public MagiaFogo(int danoBase) {
        this.danoBase = danoBase;
    }

    @Override
    public void aplicarNoGuerreiro(Guerreiro guerreiro) {
        int danoFinal = Math.max(1, danoBase - guerreiro.getArmadura());
        guerreiro.setPontosVida(guerreiro.getPontosVida() - danoFinal);
    }

    @Override
    public void aplicarNoMago(Mago mago) {
        int danoFinal = Math.max(1, danoBase - mago.getEscudoMagico());
        mago.setPontosVida(mago.getPontosVida() - danoFinal);
    }

    @Override
    public void aplicarNoArqueiro(Arqueiro arqueiro) {
        if (arqueiro.getEsquivaPercentual() < 50) {
            arqueiro.setPontosVida(arqueiro.getPontosVida() - danoBase);
        }
    }
}
