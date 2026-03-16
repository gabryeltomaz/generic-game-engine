package cartas.truco.engine;

import cartas.framework.CardGameEngine;
import cartas.framework.Jogada;
import cartas.framework.model.Hand;

import cartas.truco.model.TrucoPlayer;
import cartas.truco.model.TrucoDeck;
import cartas.truco.model.TrucoCard;
import cartas.truco.model.Dupla;
import cartas.truco.rules.TrucoRules;
import cartas.truco.config.TrucoConstants;

public class TrucoGameEngine implements CardGameEngine {

    // ===== Estado do jogo =====
    private TrucoPlayer[] jogadores;
    private Dupla[] duplas;
    private TrucoDeck baralho;

    private int jogadorAtual;
    private int jogadorQueComecaMao;
    private int jogadorQueComecouRodada;

    private int rodadaAtual;
    private int cartasJogadasNaRodada;

    private TrucoCard[] cartasNaMesa;

    // ===== Estado do Truco =====
    private int estadoTruco;
    private boolean aguardandoRespostaTruco;
    private int jogadorQuePediuTruco;
    private int duplaQuePodeAumentar;

    // ===== Pontuação =====
    private int[] placarParcial;
    private int pontuacaoAtual;

    private boolean jogoFinalizado = false;

    public TrucoGameEngine() {
        iniciarJogo();
    }

    @Override
    public void iniciarJogo() {
        inicializarJogadoresEDuplas();
        jogadorQueComecaMao = 0;
        iniciarNovaMao();
    }

    @Override
    public void jogar(int jogadorId, Jogada jogada) {

        if (jogoFinalizado) return;
        if (!(jogada instanceof TrucoJogada)) return;

        TrucoJogada tj = (TrucoJogada) jogada;

        switch (tj.getTipo()) {

            case JOGAR_CARTA:
                jogarCarta(jogadorId, tj.getIndiceCarta());
                break;

            case PEDIR_TRUCO:
                pedirTruco(jogadorId);
                break;

            case ACEITAR_TRUCO:
                aceitarTruco(jogadorId);
                break;

            case CORRER_TRUCO:
                correrTruco(jogadorId);
                break;

            case AUMENTAR_TRUCO:
                aumentarTruco(jogadorId, tj.getNovoEstadoTruco());
                break;
        }
    }

    @Override
    public int getJogadorAtual() {
        return jogadorAtual;
    }

    @Override
    public boolean isFinalizado() {
        return jogoFinalizado;
    }

    private void inicializarJogadoresEDuplas() {

        jogadores = new TrucoPlayer[4];

        for (int i = 0; i < 4; i++) {
            jogadores[i] = new TrucoPlayer(i, i % 2);
        }

        duplas = new Dupla[]{
                new Dupla(0),
                new Dupla(1)
        };
    }

    private void iniciarNovaMao() {

        baralho = new TrucoDeck();
        baralho.embaralhar();

        cartasNaMesa = new TrucoCard[4];
        placarParcial = new int[2];

        rodadaAtual = 0;
        cartasJogadasNaRodada = 0;

        jogadorAtual = jogadorQueComecaMao;
        jogadorQueComecouRodada = jogadorQueComecaMao;

        estadoTruco = TrucoConstants.TRUCO_NAO_TRUCADO;
        pontuacaoAtual = 1;
        aguardandoRespostaTruco = false;
        duplaQuePodeAumentar = -1;

        distribuirCartas();
    }

    private void distribuirCartas() {

        for (TrucoPlayer j : jogadores) {
            j.getHand().limpar();
        }

        for (int i = 0; i < 3; i++) {
            for (TrucoPlayer j : jogadores) {

                TrucoCard carta = (TrucoCard) baralho.comprarCarta();

                if (carta != null) {
                    j.getHand().adicionar(carta);
                }
            }
        }
    }

    private void jogarCarta(int jogadorId, int indice) {

        if (jogadorId != jogadorAtual) return;

        if (cartasJogadasNaRodada == 0) {
            jogadorQueComecouRodada = jogadorAtual;
        }

        Hand hand = jogadores[jogadorId].getHand();

        if (indice < 0 || indice >= hand.tamanho()) return;

        TrucoCard carta = (TrucoCard) hand.remover(indice);
        cartasNaMesa[jogadorId] = carta;

        cartasJogadasNaRodada++;

        jogadorAtual = (jogadorAtual + 1) % 4;

        if (cartasJogadasNaRodada == 4) {
            finalizarRodada();
        }
    }

    private void finalizarRodada() {

        int vencedor = TrucoRules.determinarVencedorRodada(cartasNaMesa);

        int jogadorQueComecaProxima;

        if (vencedor != -1) {

            int duplaVencedora = jogadores[vencedor].getDuplaId();
            placarParcial[duplaVencedora]++;

            jogadorQueComecaProxima = vencedor;

        } else {

            jogadorQueComecaProxima = jogadorQueComecouRodada;
        }

        limparMesa();

        cartasJogadasNaRodada = 0;
        rodadaAtual++;

        jogadorAtual = jogadorQueComecaProxima;
        jogadorQueComecaMao = jogadorQueComecaProxima;

        if (TrucoRules.verificarFimDaMao(rodadaAtual, placarParcial)) {

            int vencedorUltimaRodada =
                    (vencedor != -1) ? vencedor : jogadorQueComecaProxima;

            finalizarMao(vencedorUltimaRodada);
        }
    }

    private void limparMesa() {

        for (int i = 0; i < 4; i++) {
            cartasNaMesa[i] = null;
        }
    }

    private void finalizarMao(int vencedorUltimaRodada) {

        int duplaMao = TrucoRules.determinarDuplaVencedora(placarParcial);

        duplas[duplaMao].adicionarPontos(pontuacaoAtual);

        if (duplas[0].venceu() || duplas[1].venceu()) {
            jogoFinalizado = true;
            return;
        }

        jogadorQueComecaMao = vencedorUltimaRodada;

        iniciarNovaMao();
    }

    private void pedirTruco(int jogadorId) {

        if (aguardandoRespostaTruco) return;
        if (estadoTruco >= TrucoConstants.TRUCO_DOZE) return;
        if (cartasJogadasNaRodada >= 2) return;

        estadoTruco = TrucoConstants.TRUCO_TRUCADO;

        pontuacaoAtual = TrucoRules.calcularPontuacaoMao(estadoTruco);

        jogadorQuePediuTruco = jogadorId;

        aguardandoRespostaTruco = true;

        duplaQuePodeAumentar = jogadores[jogadorId].getDuplaId();
    }

    private void aceitarTruco(int jogadorId) {

        if (!ehDuplaAdversaria(jogadorId)) return;

        aguardandoRespostaTruco = false;

        duplaQuePodeAumentar = jogadores[jogadorId].getDuplaId();
    }

    private void correrTruco(int jogadorId) {

        if (!ehDuplaAdversaria(jogadorId)) return;

        int duplaPediu = jogadores[jogadorQuePediuTruco].getDuplaId();

        int pontos = TrucoRules.calcularPontosSeCorrer(estadoTruco);

        duplas[duplaPediu].adicionarPontos(pontos);

        jogadorQueComecaMao = jogadorQuePediuTruco;

        iniciarNovaMao();
    }

    private void aumentarTruco(int jogadorId, int novoEstado) {

        if (aguardandoRespostaTruco) return;

        if (!TrucoRules.podeAumentarTruco(estadoTruco, novoEstado)) return;

        if (jogadores[jogadorId].getDuplaId() != duplaQuePodeAumentar) return;

        estadoTruco = novoEstado;

        pontuacaoAtual = TrucoRules.calcularPontuacaoMao(estadoTruco);

        jogadorQuePediuTruco = jogadorId;

        aguardandoRespostaTruco = true;

        duplaQuePodeAumentar = 1 - jogadores[jogadorId].getDuplaId();
    }

    public boolean isAguardandoRespostaTruco() {
        return aguardandoRespostaTruco;
    }

    public boolean ehDuplaAdversaria(int jogadorId) {

        return aguardandoRespostaTruco &&
                jogadores[jogadorId].getDuplaId() !=
                        jogadores[jogadorQuePediuTruco].getDuplaId();
    }

    public int getDuplaQuePodeAumentar() {
        return duplaQuePodeAumentar;
    }

    public int getEstadoTruco() {
        return estadoTruco;
    }

    public TrucoPlayer[] getJogadores() {
        return jogadores;
    }

    public Dupla[] getDuplas() {
        return duplas;
    }

    public TrucoCard[] getCartasNaMesa() {
        return cartasNaMesa;
    }

    public int getRodadaAtual() {
        return rodadaAtual;
    }
}