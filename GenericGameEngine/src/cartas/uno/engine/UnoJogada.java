package cartas.uno.engine;

import cartas.framework.Jogada;
import cartas.uno.model.CorUno;

public class UnoJogada implements Jogada {

    private final Integer indiceCarta; // null se for compra
    private final boolean compra;
    private final CorUno corEscolhida; // apenas para coringa

    public UnoJogada(int indiceCarta) {
        this.indiceCarta = indiceCarta;
        this.compra = false;
        this.corEscolhida = null;
    }

    public UnoJogada(int indiceCarta, CorUno corEscolhida) {
        this.indiceCarta = indiceCarta;
        this.compra = false;
        this.corEscolhida = corEscolhida;
    }

    public UnoJogada() {
        this.indiceCarta = null;
        this.compra = true;
        this.corEscolhida = null;
    }

    public boolean isCompra() {
        return compra;
    }

    public int getIndiceCarta() {
        if (indiceCarta == null) {
            throw new IllegalStateException("Esta jogada é de compra.");
        }
        return indiceCarta;
    }

    public CorUno getCorEscolhida() {
        return corEscolhida;
    }
}