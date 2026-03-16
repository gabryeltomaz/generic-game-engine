package cartas.uno.model;

import cartas.framework.model.Player;

public class UnoPlayer extends Player {

    public UnoPlayer(int id) {
        super(id);
    }

    public void comprarCarta(UnoCard carta) {
        getHand().adicionar(carta);
    }

    public void comprarCartas(UnoDeck baralho, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            if (!baralho.estaVazio()) {
                getHand().adicionar(baralho.comprarCarta());
            }
        }
    }

    public boolean temCartaJogavel(UnoCard cartaTopo) {
        for (int i = 0; i < getHand().tamanho(); i++) {
            UnoCard carta = (UnoCard) getHand().get(i);
            if (carta.podeSerJogadaSobre(cartaTopo)) {
                return true;
            }
        }
        return false;
    }

    public UnoCard jogarCarta(int indice) {

        if (indice < 0 || indice >= getHand().tamanho()) {
            return null;
        }

        return (UnoCard) getHand().remover(indice);
    }

    public boolean venceu() {
        return getHand().isEmpty();
    }

    public int quantidadeCartas() {
        return getHand().tamanho();
    }
}