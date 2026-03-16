package cartas.truco.config;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public final class TrucoConstants {

    private TrucoConstants() {}

    // =========================================================
    // VALORES DAS CARTAS
    // =========================================================

    public static final String AS = "A";
    public static final String DOIS = "2";
    public static final String TRES = "3";
    public static final String QUATRO = "4";
    public static final String CINCO = "5";
    public static final String SEIS = "6";
    public static final String SETE = "7";
    public static final String VALETE = "J";
    public static final String DAMA = "Q";
    public static final String REI = "K";

    public static final List<String> VALORES =
            Arrays.asList(
                    QUATRO,
                    CINCO,
                    SEIS,
                    SETE,
                    DAMA,
                    VALETE,
                    REI,
                    AS,
                    DOIS,
                    TRES
            );

    // =========================================================
    // NAIPES
    // =========================================================

    public static final String COPAS = "Copas";
    public static final String OUROS = "Ouros";
    public static final String ESPADAS = "Espadas";
    public static final String PAUS = "Paus";

    public static final List<String> NAIPES =
            Arrays.asList(
                    COPAS,
                    OUROS,
                    ESPADAS,
                    PAUS
            );

    // =========================================================
    // FORÇA DAS CARTAS
    // =========================================================

    public static final Map<String, Integer> FORCA_CARTAS = new HashMap<>();

    static {

        FORCA_CARTAS.put(QUATRO, 1);
        FORCA_CARTAS.put(CINCO, 2);
        FORCA_CARTAS.put(SEIS, 3);
        FORCA_CARTAS.put(SETE, 4);
        FORCA_CARTAS.put(VALETE, 5);
        FORCA_CARTAS.put(DAMA, 6);
        FORCA_CARTAS.put(REI, 7);
        FORCA_CARTAS.put(AS, 8);
        FORCA_CARTAS.put(DOIS, 9);
        FORCA_CARTAS.put(TRES, 10);
    }

    // =========================================================
    // MANILHAS
    // =========================================================

    public static final int FORCA_MANILHA_4_PAUS = 14;
    public static final int FORCA_MANILHA_7_COPAS = 13;
    public static final int FORCA_MANILHA_A_ESPADAS = 12;
    public static final int FORCA_MANILHA_7_OUROS = 11;

    public static boolean isManilha(String valor, String naipe) {

        return (valor.equals(QUATRO) && naipe.equals(PAUS))
                || (valor.equals(SETE) && naipe.equals(COPAS))
                || (valor.equals(AS) && naipe.equals(ESPADAS))
                || (valor.equals(SETE) && naipe.equals(OUROS));
    }

    // =========================================================
    // ESTADOS DO TRUCO
    // =========================================================

    public static final int TRUCO_NAO_TRUCADO = 0;
    public static final int TRUCO_TRUCADO = 1;
    public static final int TRUCO_SEIS = 2;
    public static final int TRUCO_NOVE = 3;
    public static final int TRUCO_DOZE = 4;

    // =========================================================
    // PONTUAÇÃO
    // =========================================================

    public static final int PONTOS_MAO_NORMAL = 1;

    public static final int PONTOS_TRUCO = 3;
    public static final int PONTOS_SEIS = 6;
    public static final int PONTOS_NOVE = 9;
    public static final int PONTOS_DOZE = 12;

    public static final int PONTOS_VITORIA = 12;
}