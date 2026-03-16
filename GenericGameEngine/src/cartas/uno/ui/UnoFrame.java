package cartas.uno.ui;

import cartas.framework.ui.AbstractGameFrame;
import cartas.uno.engine.UnoGameEngine;
import cartas.uno.model.CorUno;
import cartas.uno.model.UnoCard;
import cartas.uno.model.UnoPlayer;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class UnoFrame extends AbstractGameFrame {

    private final UnoGameEngine engine;

    private final JButton[][] botoesCartas = new JButton[2][20];

    private final JPanel painelCartaMesa = new JPanel(new BorderLayout());
    private final JLabel lblCartaTopo = new JLabel("", JLabel.CENTER);

    private final JButton btnComprar = new JButton("Comprar Carta");

    public UnoFrame() {

        super("UNO - 2 Jogadores");

        engine = new UnoGameEngine(
                Arrays.asList(
                        new UnoPlayer(0),
                        new UnoPlayer(1)
                )
        );

        engine.iniciarJogo();
        criarMesa();
        atualizarInterface();

        setVisible(true);
    }

    // =========================================================
    // MESA
    // =========================================================

    private void criarMesa() {

        JPanel mesa = new JPanel(new BorderLayout());

        painelCartaMesa.setPreferredSize(new Dimension(160, 220));
        painelCartaMesa.setBorder(BorderFactory.createLineBorder(Color.BLACK, 5));
        painelCartaMesa.setBackground(Color.WHITE);

        lblCartaTopo.setFont(new Font("Arial", Font.BOLD, 32));
        lblCartaTopo.setHorizontalAlignment(SwingConstants.CENTER);
        lblCartaTopo.setVerticalAlignment(SwingConstants.CENTER);

        painelCartaMesa.add(lblCartaTopo, BorderLayout.CENTER);

        JPanel centralizador = new JPanel(new GridBagLayout());
        centralizador.add(painelCartaMesa);

        mesa.add(centralizador, BorderLayout.CENTER);

        btnComprar.addActionListener(e -> {

            if (engine.isFinalizado()) return;

            engine.comprarCarta();
            atualizarInterface();
        });

        mesa.add(btnComprar, BorderLayout.SOUTH);

        painelCentral.add(mesa, BorderLayout.CENTER);

        painelCentral.add(criarPainelJogador(0), BorderLayout.SOUTH);
        painelCentral.add(criarPainelJogador(1), BorderLayout.NORTH);
    }

    // =========================================================
    // PAINEL DO JOGADOR
    // =========================================================

    private JPanel criarPainelJogador(int jogadorId) {

        JPanel painel = new JPanel(new FlowLayout());
        painel.setBorder(BorderFactory.createTitledBorder("Jogador " + jogadorId));

        for (int i = 0; i < 20; i++) {

            int idx = i;

            JButton btn = new JButton();
            btn.setPreferredSize(new Dimension(100, 100));

            btn.addActionListener(e -> {

                if (engine.isFinalizado()) return;

                if (jogadorId == engine.getJogadorAtual()) {

                    UnoPlayer jogador = engine.getJogadores()[jogadorId];

                    if (idx < jogador.quantidadeCartas()) {

                        UnoCard carta = (UnoCard) jogador.getHand().get(idx);

                        if (carta.ehCuringa()) {

                            CorUno cor = mostrarEscolhaCoringa();

                            if (cor != null) {
                                engine.jogarCarta(idx, cor);
                            }

                        } else {

                            engine.jogarCarta(idx);
                        }

                        atualizarInterface();
                    }
                }
            });

            botoesCartas[jogadorId][i] = btn;
            painel.add(btn);
        }

        return painel;
    }

    // =========================================================
    // ESCOLHA DE COR DO CURINGA
    // =========================================================

    private CorUno mostrarEscolhaCoringa() {

        Object[] opcoes = {
                "Vermelho",
                "Azul",
                "Verde",
                "Amarelo"
        };

        int escolha = JOptionPane.showOptionDialog(
                this,
                "Escolha a cor:",
                "Coringa",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );

        switch (escolha) {
            case 0: return CorUno.VERMELHO;
            case 1: return CorUno.AZUL;
            case 2: return CorUno.VERDE;
            case 3: return CorUno.AMARELO;
            default: return null;
        }
    }

    // =========================================================
    // ATUALIZAÇÃO
    // =========================================================

    @Override
    protected void atualizarInterface() {

        // 🔥 VERIFICAR VITÓRIA
        if (engine.isFinalizado()) {

            UnoPlayer vencedor = engine.getVencedor();

            JOptionPane.showMessageDialog(
                    this,
                    "Jogador " + vencedor.getId() + " venceu!",
                    "Fim de Jogo",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        UnoCard topo = engine.getCartaTopo();

        if (topo != null) {

            //isso aqui foi tirado de onde??

            lblCartaTopo.setText(
                    "<html><center>" +
                            (topo.ehNumerica()
                                    ? topo.getNumero()
                                    : topo.getTipo().getNomeFormatado()) +
                            "</center></html>"
            );

            switch (engine.getCorAtual()) {
                case VERMELHO:
                    painelCartaMesa.setBackground(Color.RED);
                    lblCartaTopo.setForeground(Color.WHITE);
                    break;
                case AZUL:
                    painelCartaMesa.setBackground(Color.BLUE);
                    lblCartaTopo.setForeground(Color.WHITE);
                    break;
                case VERDE:
                    painelCartaMesa.setBackground(Color.GREEN.darker());
                    lblCartaTopo.setForeground(Color.WHITE);
                    break;
                case AMARELO:
                    painelCartaMesa.setBackground(Color.YELLOW);
                    lblCartaTopo.setForeground(Color.BLACK);
                    break;
                default:
                    painelCartaMesa.setBackground(Color.BLACK);
                    lblCartaTopo.setForeground(Color.WHITE);
            }

        } else {
            lblCartaTopo.setText("");
        }

        UnoPlayer[] jogadores = engine.getJogadores();

        for (int j = 0; j < 2; j++) {

            int tamanhoMao = jogadores[j].quantidadeCartas();

            for (int i = 0; i < 20; i++) {

                JButton botao = botoesCartas[j][i];

                if (i < tamanhoMao) {

                    UnoCard carta = (UnoCard) jogadores[j].getHand().get(i);

                    botao.setText(
                            "<html><center>" +
                                    carta.getCor().getNomeFormatado() +
                                    "<br>" +
                                    (carta.ehNumerica()
                                            ? carta.getNumero()
                                            : carta.getTipo().getNomeFormatado()) +
                                    "</center></html>"
                    );

                    botao.setOpaque(true);
                    botao.setContentAreaFilled(true);
                    botao.setBorderPainted(false);

                    switch (carta.getCor()) {
                        case VERMELHO:
                            botao.setBackground(Color.RED);
                            botao.setForeground(Color.WHITE);
                            break;
                        case AZUL:
                            botao.setBackground(Color.BLUE);
                            botao.setForeground(Color.WHITE);
                            break;
                        case VERDE:
                            botao.setBackground(Color.GREEN.darker());
                            botao.setForeground(Color.WHITE);
                            break;
                        case AMARELO:
                            botao.setBackground(Color.YELLOW);
                            botao.setForeground(Color.BLACK);
                            break;
                        case CURINGA:
                            botao.setBackground(Color.BLACK);
                            botao.setForeground(Color.WHITE);
                            break;
                    }

                    botao.setVisible(true);
                    botao.setEnabled(j == engine.getJogadorAtual());

                } else {
                    botao.setVisible(false);
                }
            }
        }

        lblEstado.setText("Jogador Atual: " + engine.getJogadorAtual());

        lblPontuacao.setText(
                "Cartas Restantes no Baralho: " + engine.getQuantidadeCartasBaralho()
        );
    }
}