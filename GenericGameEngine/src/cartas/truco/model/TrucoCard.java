package cartas.truco.model;

import cartas.framework.model.Card;

import java.util.Objects;

public class TrucoCard extends Card {

    private final String valor;
    private final String naipe;

    public TrucoCard(String valor, String naipe) {
        this.valor = valor;
        this.naipe = naipe;
    }

    public String getValor() {
        return valor;
    }

    public String getNaipe() {
        return naipe;
    }

    public int getForca() {

        switch (valor) {
            case "3": return 10;
            case "2": return 9;
            case "A": return 8;
            case "K": return 7;
            case "Q": return 6;
            case "J": return 5;
            case "7": return 4;
            case "6": return 3;
            case "5": return 2;
            case "4": return 1;
            default: return 0;
        }
    }

    public String getSimboloNaipe() {
        switch (naipe.toLowerCase()) {
            case "espadas": return "♠";
            case "copas": return "♥";
            case "ouros": return "♦";
            case "paus": return "♣";
            default: return "?";
        }
    }

    @Override
    public String toString() {
        return valor + getSimboloNaipe();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        // Verifica se o objeto recebido é uma instancia de TrucoCard.
        // O metodo equals recebe qualquer Object, então precisamos garantir
        // que ele seja do mesmo tipo antes de comparar atributos.

        //Onde voce arrumou isso??
        //no stackoverflow

        if (!(o instanceof TrucoCard))
            return false;

        TrucoCard carta = (TrucoCard) o;

        return Objects.equals(valor, carta.valor) && Objects.equals(naipe, carta.naipe);
    }
}