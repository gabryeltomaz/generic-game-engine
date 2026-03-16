package cartas.uno.config;

public final class UnoConstants {

    private UnoConstants() {

    }

    public static final int TAMANHO_INICIAL_MAO = 7;
    public static final int MINIMO_JOGADORES = 2;
    public static final int MAXIMO_JOGADORES = 4;

    public static final int MENOR_NUMERO_CARTA = 0;
    public static final int MAIOR_NUMERO_CARTA = 9;

    public static final String COR_VERMELHA = "VERMELHA";
    public static final String COR_AZUL = "AZUL";
    public static final String COR_VERDE = "VERDE";
    public static final String COR_AMARELA = "AMARELA";
    public static final String COR_CURINGA = "CURINGA";

    public static final String[] CORES_PADRAO = {
            COR_VERMELHA,
            COR_AZUL,
            COR_VERDE,
            COR_AMARELA
    };

    // ===============================
    // CARTAS ESPECIAIS
    // ===============================

    public static final String ACAO_PULAR = "PULAR";
    public static final String ACAO_INVERTER = "INVERTER";
    public static final String ACAO_COMPRAR_DOIS = "COMPRAR_DOIS";
    public static final String ACAO_CURINGA = "CURINGA";
    public static final String ACAO_CURINGA_COMPRAR_QUATRO = "CURINGA_COMPRAR_QUATRO";

    // ===============================
    // CPONTOS
    // ===============================

    public static final int PONTOS_CARTA_ACAO = 20;
    public static final int PONTOS_CURINGA = 50;
}