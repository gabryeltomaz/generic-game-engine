package cartas.uno.model;

import java.util.Arrays;
import java.util.List;

public enum CorUno {

    VERMELHO,
    AZUL,
    VERDE,
    AMARELO,
    CURINGA;

    public static List<CorUno> coresPadrao() {
        return Arrays.asList(VERMELHO, AZUL, VERDE, AMARELO);
    }

    public boolean ehCuringa() {
        return this == CURINGA;
    }

    public String getNomeFormatado() {
        switch (this) {
            case VERMELHO:
                return "Vermelho";
            case AZUL:
                return "Azul";
            case VERDE:
                return "Verde";
            case AMARELO:
                return "Amarelo";
            case CURINGA:
                return "Curinga";
            default:
                return this.name();
        }
    }
}