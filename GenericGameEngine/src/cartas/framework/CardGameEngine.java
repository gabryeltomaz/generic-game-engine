package cartas.framework;

public interface CardGameEngine {

    void iniciarJogo();

    void jogar(int jogadorId, Jogada jogada);

    int getJogadorAtual();

    boolean isFinalizado();
}