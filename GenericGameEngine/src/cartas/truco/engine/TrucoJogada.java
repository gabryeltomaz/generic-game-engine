package cartas.truco.engine;

import cartas.framework.Jogada;
import cartas.truco.config.TrucoConstants;

public class TrucoJogada implements Jogada {

    public enum Tipo {
        JOGAR_CARTA,
        PEDIR_TRUCO,
        AUMENTAR_TRUCO,
        ACEITAR_TRUCO,
        CORRER_TRUCO
    }

    private Tipo tipo;
    private Integer indiceCarta;
    private Integer novoEstadoTruco;

    private TrucoJogada(Tipo tipo) {
        this.tipo = tipo;
    }

    // =========================================================
    // JOGADA DE CARTA
    // =========================================================

    public static TrucoJogada jogarCarta(int indice) {
        TrucoJogada j = new TrucoJogada(Tipo.JOGAR_CARTA);
        j.indiceCarta = indice;
        return j;
    }

    // =========================================================
    // TRUCO
    // =========================================================

    public static TrucoJogada pedirTruco() {
        return new TrucoJogada(Tipo.PEDIR_TRUCO);
    }

    public static TrucoJogada aceitarTruco() {
        return new TrucoJogada(Tipo.ACEITAR_TRUCO);
    }

    public static TrucoJogada correrTruco() {
        return new TrucoJogada(Tipo.CORRER_TRUCO);
    }

    // =========================================================
    // AUMENTAR
    // =========================================================

    public static TrucoJogada pedirSeis() {
        TrucoJogada j = new TrucoJogada(Tipo.AUMENTAR_TRUCO);
        j.novoEstadoTruco = TrucoConstants.TRUCO_SEIS;
        return j;
    }

    public static TrucoJogada pedirNove() {
        TrucoJogada j = new TrucoJogada(Tipo.AUMENTAR_TRUCO);
        j.novoEstadoTruco = TrucoConstants.TRUCO_NOVE;
        return j;
    }

    public static TrucoJogada pedirDoze() {
        TrucoJogada j = new TrucoJogada(Tipo.AUMENTAR_TRUCO);
        j.novoEstadoTruco = TrucoConstants.TRUCO_DOZE;
        return j;
    }

    // =========================================================
    // GETTERS
    // =========================================================

    public Tipo getTipo() {
        return tipo;
    }

    public Integer getIndiceCarta() {
        return indiceCarta;
    }

    public Integer getNovoEstadoTruco() {
        return novoEstadoTruco;
    }
}