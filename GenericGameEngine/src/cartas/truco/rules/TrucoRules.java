package cartas.truco.rules;

import cartas.truco.model.TrucoCard;
import cartas.truco.config.TrucoConstants;

public final class TrucoRules {

    private TrucoRules() {}

    private static int calcularForcaCarta(TrucoCard carta) {

        String valor = carta.getValor();
        String naipe = carta.getNaipe();

        // ===== MANILHAS =====

        if (valor.equals(TrucoConstants.QUATRO) && naipe.equals(TrucoConstants.PAUS)) {
            return TrucoConstants.FORCA_MANILHA_4_PAUS;
        }

        if (valor.equals(TrucoConstants.SETE) && naipe.equals(TrucoConstants.COPAS)) {
            return TrucoConstants.FORCA_MANILHA_7_COPAS;
        }

        if (valor.equals(TrucoConstants.AS) && naipe.equals(TrucoConstants.ESPADAS)) {
            return TrucoConstants.FORCA_MANILHA_A_ESPADAS;
        }

        if (valor.equals(TrucoConstants.SETE) && naipe.equals(TrucoConstants.OUROS)) {
            return TrucoConstants.FORCA_MANILHA_7_OUROS;
        }

        // ===== CARTAS NORMAIS =====

        return TrucoConstants.FORCA_CARTAS.get(valor);
    }

    // =========================================================
    // VENCEDOR DA RODADA
    // =========================================================

    public static int determinarVencedorRodada(TrucoCard[] cartasNaMesa) {

        if (cartasNaMesa == null || cartasNaMesa.length != 4) {
            throw new IllegalArgumentException("Mesa inválida.");
        }

        int vencedor = -1;
        int forcaMax = -1;
        int quantidadeMaior = 0;

        for (int i = 0; i < 4; i++) {

            if (cartasNaMesa[i] == null) continue;

            int forca = calcularForcaCarta(cartasNaMesa[i]);

            if (forca > forcaMax) {

                forcaMax = forca;
                vencedor = i;
                quantidadeMaior = 1;

            } else if (forca == forcaMax) {

                quantidadeMaior++;
            }
        }

        if (quantidadeMaior > 1) {
            return -1; // empate
        }

        return vencedor;
    }

    // =========================================================
    // FIM DA MÃO
    // =========================================================

    public static boolean verificarFimDaMao(int rodadaAtual, int[] placarParcial) {

        if (placarParcial[0] == 2 || placarParcial[1] == 2) {
            return true;
        }

        return rodadaAtual >= 3;
    }

    // =========================================================
    // VENCEDORES
    // =========================================================

    public static int determinarDuplaVencedora(int[] placarParcial) {

        if (placarParcial[0] > placarParcial[1]) {
            return 0;
        }

        if (placarParcial[1] > placarParcial[0]) {
            return 1;
        }

        return 0;
    }

    // =========================================================
    // PONTUAÇÃO
    // =========================================================

    public static int calcularPontuacaoMao(int estadoTruco) {

        switch (estadoTruco) {

            case TrucoConstants.TRUCO_TRUCADO:
                return TrucoConstants.PONTOS_TRUCO;

            case TrucoConstants.TRUCO_SEIS:
                return TrucoConstants.PONTOS_SEIS;

            case TrucoConstants.TRUCO_NOVE:
                return TrucoConstants.PONTOS_NOVE;

            case TrucoConstants.TRUCO_DOZE:
                return TrucoConstants.PONTOS_DOZE;

            case TrucoConstants.TRUCO_NAO_TRUCADO:
            default:
                return TrucoConstants.PONTOS_MAO_NORMAL;
        }
    }

    // =========================================================
    // CORRER DO TRUCO
    // =========================================================

    public static int calcularPontosSeCorrer(int estadoTruco) {

        switch (estadoTruco) {

            case TrucoConstants.TRUCO_TRUCADO:
                return 1;

            case TrucoConstants.TRUCO_SEIS:
                return 3;

            case TrucoConstants.TRUCO_NOVE:
                return 6;

            case TrucoConstants.TRUCO_DOZE:
                return 9;

            default:
                return 1;
        }
    }

    // =========================================================
    // AUMENTAR TRUCO
    // =========================================================

    public static boolean podeAumentarTruco(int estadoAtual, int novoEstado) {

        return (estadoAtual == TrucoConstants.TRUCO_TRUCADO &&
                novoEstado == TrucoConstants.TRUCO_SEIS)

                || (estadoAtual == TrucoConstants.TRUCO_SEIS &&
                novoEstado == TrucoConstants.TRUCO_NOVE)

                || (estadoAtual == TrucoConstants.TRUCO_NOVE &&
                novoEstado == TrucoConstants.TRUCO_DOZE);
    }
}