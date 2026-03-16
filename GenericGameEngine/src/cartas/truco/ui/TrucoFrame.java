package cartas.truco.ui;

import cartas.framework.ui.AbstractGameFrame;
import cartas.truco.engine.TrucoGameEngine;
import cartas.truco.engine.TrucoJogada;
import cartas.truco.model.TrucoPlayer;
import cartas.truco.model.Dupla;
import cartas.truco.config.TrucoConstants;
import cartas.framework.model.Card;
import cartas.framework.model.Hand;

import javax.swing.*;
import java.awt.*;

public class TrucoFrame extends AbstractGameFrame {

    private final TrucoGameEngine engine;

    private final JButton[][] botoesCartas = new JButton[4][3];

    private final JButton[] botoesTruco = new JButton[4];
    private final JButton[] botoesAceitar = new JButton[4];
    private final JButton[] botoesCorrer = new JButton[4];
    private final JButton[] botoesAumentar = new JButton[4];

    private final JLabel[] labelsMesa = new JLabel[4];

    public TrucoFrame() {

        super("Truco - 4 Jogadores");

        engine = new TrucoGameEngine();

        criarPainelMesa();

        atualizarInterface();

        setVisible(true);
    }

    private void criarPainelMesa() {

        JPanel mesa = new JPanel(new GridLayout(2, 2, 10, 10));
        mesa.setBorder(BorderFactory.createTitledBorder("Mesa"));

        for (int i = 0; i < 4; i++) {
            labelsMesa[i] = new JLabel("Jogador " + i, JLabel.CENTER);
            labelsMesa[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            mesa.add(labelsMesa[i]);
        }

        painelCentral.add(mesa, BorderLayout.CENTER);

        painelCentral.add(criarPainelJogador(0), BorderLayout.SOUTH);
        painelCentral.add(criarPainelJogador(2), BorderLayout.NORTH);
        painelCentral.add(criarPainelJogador(1), BorderLayout.EAST);
        painelCentral.add(criarPainelJogador(3), BorderLayout.WEST);
    }

    private JPanel criarPainelJogador(int jogadorId) {

        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createTitledBorder("Jogador " + jogadorId));

        JPanel cartas = new JPanel(new FlowLayout());

        for (int i = 0; i < 3; i++) {

            int idx = i;

            JButton btn = new JButton();
            btn.setPreferredSize(new Dimension(90, 100));

            btn.addActionListener(e -> {
                if (jogadorId == engine.getJogadorAtual()) {
                    engine.jogar(jogadorId, TrucoJogada.jogarCarta(idx));
                    atualizarInterface();
                }
            });

            botoesCartas[jogadorId][i] = btn;
            cartas.add(btn);
        }

        painel.add(cartas);

        JPanel acoes = new JPanel(new FlowLayout());

        JButton btnTruco = new JButton("Truco");
        btnTruco.addActionListener(e -> {
            engine.jogar(jogadorId, TrucoJogada.pedirTruco());
            atualizarInterface();
        });

        JButton btnAceitar = new JButton("Aceitar");
        btnAceitar.addActionListener(e -> {
            engine.jogar(jogadorId, TrucoJogada.aceitarTruco());
            atualizarInterface();
        });

        JButton btnCorrer = new JButton("Correr");
        btnCorrer.addActionListener(e -> {
            engine.jogar(jogadorId, TrucoJogada.correrTruco());
            atualizarInterface();
        });

        JButton btnAumentar = new JButton("Aumentar");
        btnAumentar.addActionListener(e -> {

            int estado = engine.getEstadoTruco();

            if (estado == TrucoConstants.TRUCO_TRUCADO) {
                engine.jogar(jogadorId, TrucoJogada.pedirSeis());
            } else if (estado == TrucoConstants.TRUCO_SEIS) {
                engine.jogar(jogadorId, TrucoJogada.pedirNove());
            } else if (estado == TrucoConstants.TRUCO_NOVE) {
                engine.jogar(jogadorId, TrucoJogada.pedirDoze());
            }

            atualizarInterface();
        });

        botoesTruco[jogadorId] = btnTruco;
        botoesAceitar[jogadorId] = btnAceitar;
        botoesCorrer[jogadorId] = btnCorrer;
        botoesAumentar[jogadorId] = btnAumentar;

        acoes.add(btnTruco);
        acoes.add(btnAceitar);
        acoes.add(btnCorrer);
        acoes.add(btnAumentar);

        painel.add(acoes);

        return painel;
    }

    @Override
    protected void atualizarInterface() {

        TrucoPlayer[] jogadores = engine.getJogadores();
        Card[] mesa = engine.getCartasNaMesa();

        boolean aguardandoTruco = engine.isAguardandoRespostaTruco();

        for (int j = 0; j < 4; j++) {

            Hand hand = jogadores[j].getHand();

            for (int i = 0; i < 3; i++) {

                if (i < hand.tamanho()) {

                    Card carta = hand.get(i);
                    botoesCartas[j][i].setText(carta.toString());
                    botoesCartas[j][i].setEnabled(j == engine.getJogadorAtual());

                } else {
                    botoesCartas[j][i].setText("");
                    botoesCartas[j][i].setEnabled(false);
                }
            }

            boolean ehAtual = j == engine.getJogadorAtual();
            int dupla = jogadores[j].getDuplaId();

            botoesTruco[j].setEnabled(ehAtual && !aguardandoTruco);

            botoesAceitar[j].setEnabled(
                    aguardandoTruco && engine.ehDuplaAdversaria(j)
            );

            botoesCorrer[j].setEnabled(
                    aguardandoTruco && engine.ehDuplaAdversaria(j)
            );

            botoesAumentar[j].setEnabled(
                    !aguardandoTruco &&
                            engine.getDuplaQuePodeAumentar() == dupla &&
                            engine.getEstadoTruco() < TrucoConstants.TRUCO_DOZE
            );

            if (mesa[j] != null) {
                labelsMesa[j].setText("Jogador " + j + ": " + mesa[j]);
            } else {
                labelsMesa[j].setText("Jogador " + j);
            }
        }

        lblEstado.setText(
                "Rodada " + engine.getRodadaAtual()
                        + " - Jogador Atual: " + engine.getJogadorAtual()
        );

        Dupla[] duplas = engine.getDuplas();

        lblPontuacao.setText(
                "Dupla 0: " + duplas[0].getPontuacao()
                        + " | Dupla 1: " + duplas[1].getPontuacao()
        );
    }
}