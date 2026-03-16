package cartas.uno.engine;

import cartas.framework.CardGameEngine;
import cartas.framework.Jogada;
import cartas.uno.model.*;
import cartas.uno.rules.UnoRules;

import java.util.ArrayList;
import java.util.List;

public class UnoGameEngine implements CardGameEngine {

    private final List<UnoPlayer> jogadores = new ArrayList<>();
    private final UnoDeck baralho = new UnoDeck();

    private UnoCard cartaTopo;
    private CorUno corAtual;

    private int indiceJogadorAtual = 0;
    private int direcao = 1;

    private UnoPlayer vencedor;
    private boolean finalizado = false;

    public UnoGameEngine(List<UnoPlayer> jogadores) {

        if (jogadores.size() < 2) {
            throw new IllegalArgumentException("UNO precisa de no mínimo 2 jogadores.");
        }

        this.jogadores.addAll(jogadores);
    }

    // =========================================================
    // MÉTODOS DO FRAMEWORK
    // =========================================================

    @Override
    public void iniciarJogo() {
        distribuirCartasIniciais();
        iniciarCartaTopo();
    }

    @Override
    public void jogar(int jogadorId, Jogada jogada) {

        if (finalizado) return;

        if (jogadorId != indiceJogadorAtual) return;

        if (!(jogada instanceof UnoJogada)) return;

        UnoJogada uj = (UnoJogada) jogada;

        if (uj.isCompra()) {
            comprarCarta();
        } else {
            jogarCarta(uj.getIndiceCarta(), uj.getCorEscolhida());
        }
    }

    @Override
    public int getJogadorAtual() {
        return indiceJogadorAtual;
    }

    @Override
    public boolean isFinalizado() {
        return finalizado;
    }

    // =========================================================
    // INICIALIZAÇÃO (PARA DE MEXER ISSO)
    // =========================================================

    public void distribuirCartasIniciais() {
        for (UnoPlayer jogador : jogadores) {
            jogador.comprarCartas(baralho, 7);
        }
    }

    public void iniciarCartaTopo() {
        do {
            cartaTopo = baralho.comprarCarta();
        } while (cartaTopo.ehCuringa());

        corAtual = cartaTopo.getCor();
    }

    // =========================================================
    // GETTERS PRA UI
    // =========================================================

    public UnoPlayer[] getJogadores() {
        return jogadores.toArray(new UnoPlayer[0]);
    }

    public UnoCard getCartaTopo() {
        return cartaTopo;
    }

    public CorUno getCorAtual() {
        return corAtual;
    }

    public int getQuantidadeCartasBaralho() {
        return baralho.quantidadeRestante();
    }

    public UnoPlayer getVencedor() {
        return vencedor;
    }

    public void jogarCarta(int indiceCarta) {
        jogarCarta(indiceCarta, null);
    }

    public void jogarCarta(int indiceCarta, CorUno corEscolhida) {

        UnoPlayer jogadorAtual = getJogadorAtualInterno();

        if (indiceCarta < 0 || indiceCarta >= jogadorAtual.getHand().tamanho()) {
            return;
        }

        UnoCard cartaEscolhida =
                (UnoCard) jogadorAtual.getHand().get(indiceCarta);

        if (!UnoRules.validarJogada(cartaEscolhida, cartaTopo, corAtual)) {
            return;
        }

        UnoCard cartaJogada = jogadorAtual.jogarCarta(indiceCarta);

        cartaTopo = cartaJogada;

        if (cartaJogada.ehCuringa()) {

            if (corEscolhida == null) {
                return;
            }

            definirCorCuringa(corEscolhida);

        } else {
            corAtual = cartaJogada.getCor();
        }

        UnoRules.aplicarEfeito(cartaJogada, this);

        if (jogadorAtual.venceu()) {
            vencedor = jogadorAtual;
            finalizado = true;
            return;
        }

        avancarTurno();
    }

    public void comprarCarta() {

        UnoPlayer jogadorAtual = getJogadorAtualInterno();

        if (baralho.estaVazio()) return;

        jogadorAtual.comprarCarta(baralho.comprarCarta());

        avancarTurno();
    }

    public UnoPlayer getJogadorAtualInterno() {
        return jogadores.get(indiceJogadorAtual);
    }

    public void avancarTurno() {
        indiceJogadorAtual =
                (indiceJogadorAtual + direcao + jogadores.size())
                        % jogadores.size();
    }

    // =========================================================
    // MÉTODOS CHAMADOS PELO UNORULES
    // =========================================================

    public void pularProximoJogador() {
        avancarTurno();
    }

    public void inverterOrdem() {
        direcao *= -1;
    }

    public void forcarCompra(int quantidade) {

        avancarTurno();
        UnoPlayer proximo = getJogadorAtualInterno();

        for (int i = 0; i < quantidade; i++) {
            if (!baralho.estaVazio()) {
                proximo.comprarCarta(baralho.comprarCarta());
            }
        }
    }

    public void definirCorCuringa(CorUno novaCor) {
        this.corAtual = novaCor;
    }
}