package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MagiaVisitorTest {

    @Test
    void deveAplicarFogoNoGuerreiroConsiderandoArmadura() {
        Guerreiro guerreiro = new Guerreiro("Arthur", 100, 8);

        guerreiro.aceitar(new MagiaFogo(30));

        assertEquals(78, guerreiro.getPontosVida());
    }

    @Test
    void deveAplicarDanoMinimoNoGuerreiroQuandoArmaduraSuperaDano() {
        Guerreiro guerreiro = new Guerreiro("Arthur", 100, 50);

        guerreiro.aceitar(new MagiaFogo(30));

        assertEquals(99, guerreiro.getPontosVida());
    }

    @Test
    void deveAplicarFogoNoMagoConsiderandoEscudoMagico() {
        Mago mago = new Mago("Merlin", 80, 10);

        mago.aceitar(new MagiaFogo(25));

        assertEquals(65, mago.getPontosVida());
    }

    @Test
    void deveDobrarCuraAplicadaNoMago() {
        Mago mago = new Mago("Merlin", 80, 10);

        mago.aceitar(new MagiaCura(15));

        assertEquals(110, mago.getPontosVida());
    }

    @Test
    void deveAplicarCuraNormalNoGuerreiroEArqueiro() {

        Guerreiro guerreiro = new Guerreiro("Arthur", 100, 8);
        Arqueiro arqueiro = new Arqueiro("Robin", 70, 60);
        MagiaCura magiaCura = new MagiaCura(20);


        guerreiro.aceitar(magiaCura);
        arqueiro.aceitar(magiaCura);


        assertEquals(120, guerreiro.getPontosVida());
        assertEquals(90, arqueiro.getPontosVida());
    }

    @Test
    void deveAplicarFogoNoArqueiroComEsquivaMenorQueCinquenta() {
        Arqueiro arqueiro = new Arqueiro("Robin", 70, 49);

        arqueiro.aceitar(new MagiaFogo(25));

        assertEquals(45, arqueiro.getPontosVida());
    }

    @Test
    void naoDeveAplicarFogoNoArqueiroComEsquivaMaiorOuIgualACinquenta() {
        Arqueiro arqueiro = new Arqueiro("Robin", 70, 50);

        arqueiro.aceitar(new MagiaFogo(25));

        assertEquals(70, arqueiro.getPontosVida());
    }
}
