package cartas.framework.model;

/**
  Classe base abstrata para qualquer tipo de carta.

  O framework não conhece regras específicas

  Cada jogo deve criar sua própria classe
  que estende Card e define seus atributos
  e comportamentos.
 */

public abstract class Card {

    /**
     * Representação textual da carta.
     * Cada jogo deve implementar de um jeito.
     */

    @Override
    public abstract String toString();

}