package cartas.uno.model;

public enum TipoCartaUno {

    NUMERO("Número"),
    PULAR("Bloqueio"),
    INVERTER("Inverter"),
    COMPRAR_DOIS("+2"),
    CURINGA("Coringa"),
    CURINGA_COMPRAR_QUATRO("+4");

    private final String nomeFormatado;

    TipoCartaUno(String nomeFormatado) {
        this.nomeFormatado = nomeFormatado;
    }

    public String getNomeFormatado() {
        return nomeFormatado;
    }

    public boolean ehNumerica() {
        return this == NUMERO;
    }

    public boolean ehAcao() {
        return this == PULAR || this == INVERTER || this == COMPRAR_DOIS;
    }

    public boolean ehCuringa() {
        return this == CURINGA || this == CURINGA_COMPRAR_QUATRO;
    }
}