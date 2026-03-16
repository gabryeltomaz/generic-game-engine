package cartas.framework.ui;

import javax.swing.*;
import java.awt.*;

public abstract class AbstractGameFrame extends JFrame {

    protected final JLabel lblEstado = new JLabel("", JLabel.CENTER);
    protected final JLabel lblPontuacao = new JLabel("", JLabel.CENTER);

    protected final JPanel painelCentral = new JPanel(new BorderLayout());

    public AbstractGameFrame(String titulo) {

        setTitle(titulo);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        criarPainelTopo();

        add(painelCentral, BorderLayout.CENTER);

        setSize(1000, 750);
        setLocationRelativeTo(null);
    }

    private void criarPainelTopo() {

        JPanel painel = new JPanel(new GridLayout(2, 1));

        lblEstado.setFont(new Font("Arial", Font.BOLD, 18));
        lblPontuacao.setFont(new Font("Arial", Font.BOLD, 16));

        painel.add(lblEstado);
        painel.add(lblPontuacao);

        add(painel, BorderLayout.NORTH);
    }

    /**
     * Cada jogo deve implementar como atualizar a interface.
     */
    protected abstract void atualizarInterface();
}