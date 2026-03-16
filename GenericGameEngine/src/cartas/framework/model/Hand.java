package cartas.framework.model;

import java.util.ArrayList;
import java.util.List;

public class Hand {

    private final List<Card> cartas;

    public Hand() {
        this.cartas = new ArrayList<>();
    }

    public Card get(int indice) {
        if (indice < 0 || indice >= cartas.size()) {
            throw new IndexOutOfBoundsException("Índice inválido.");
        }
        return cartas.get(indice);
    }

    public void adicionar(Card carta) {
        if (carta != null) {
            cartas.add(carta);
        }
    }

    // Remove por índice
    public Card remover(int indice) {
        if (indice < 0 || indice >= cartas.size()) {
            throw new IndexOutOfBoundsException("Índice inválido.");
        }
        return cartas.remove(indice);
    }

    // Tamanho da mão
    public int tamanho() {
        return cartas.size();
    }

    // Limpa mão
    public void limpar() {
        cartas.clear();
    }

    // Verifica se ta vazia
    public boolean isEmpty() {
        return cartas.isEmpty();
    }

    // Retorna copia
    public List<Card> getCartas() {
        return new ArrayList<>(cartas);
    }
}