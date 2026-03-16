package cartas.framework.model;

import java.util.*;

public class Deck {

    private List<Card> cartas;

    public Deck() {
        cartas = new ArrayList<>();
    }

    protected void adicionarCarta(Card carta) {
        cartas.add(carta);
    }

    public void embaralhar() {
        Collections.shuffle(cartas);
    }

    public Card comprarCarta() {
        if (cartas.isEmpty()) return null;
        return cartas.remove(0);
    }

    public List<Card> getCartas() {
        return new ArrayList<>(cartas);
    }
}