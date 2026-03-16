package cartas.uno.model;

import cartas.framework.model.Deck;

public class UnoDeck extends Deck {

    public UnoDeck() {
        inicializarBaralho();
        embaralhar();
    }

    private void inicializarBaralho() {

        for (CorUno cor : CorUno.coresPadrao()) {

            adicionarCarta(new UnoCard(cor, TipoCartaUno.NUMERO, 0));

            for (int i = 1; i <= 9; i++) {
                adicionarCarta(new UnoCard(cor, TipoCartaUno.NUMERO, i));
                adicionarCarta(new UnoCard(cor, TipoCartaUno.NUMERO, i));
            }

            adicionarCarta(new UnoCard(cor, TipoCartaUno.PULAR, null));
            adicionarCarta(new UnoCard(cor, TipoCartaUno.PULAR, null));

            adicionarCarta(new UnoCard(cor, TipoCartaUno.INVERTER, null));
            adicionarCarta(new UnoCard(cor, TipoCartaUno.INVERTER, null));

            adicionarCarta(new UnoCard(cor, TipoCartaUno.COMPRAR_DOIS, null));
            adicionarCarta(new UnoCard(cor, TipoCartaUno.COMPRAR_DOIS, null));
        }

        for (int i = 0; i < 4; i++) {
            adicionarCarta(new UnoCard(CorUno.CURINGA, TipoCartaUno.CURINGA, null));
            adicionarCarta(new UnoCard(CorUno.CURINGA, TipoCartaUno.CURINGA_COMPRAR_QUATRO, null));
        }
    }

    public UnoCard comprarCarta() {
        return (UnoCard) super.comprarCarta();
    }

    public int quantidadeRestante() {
        return getCartas().size();
    }

    public boolean estaVazio() {
        return getCartas().isEmpty();
    }


}