package cartas.uno.model;

import cartas.framework.model.Card;

import java.util.Objects;

public class UnoCard extends Card {

    private final CorUno cor;
    private final TipoCartaUno tipo;
    private final Integer numero;

    public UnoCard(CorUno cor, TipoCartaUno tipo, Integer numero) {

        this.cor = Objects.requireNonNull(cor, "Cor não pode ser nula");
        this.tipo = Objects.requireNonNull(tipo, "Tipo não pode ser nulo");

        if (tipo.ehNumerica()) {
            if (numero == null || numero < 0 || numero > 9) {
                throw new IllegalArgumentException("Carta numérica deve ter número entre 0 e 9");
            }
            this.numero = numero;
        } else {
            this.numero = null;
        }
    }

    public CorUno getCor() {
        return cor;
    }

    public TipoCartaUno getTipo() {
        return tipo;
    }

    public Integer getNumero() {
        return numero;
    }

    public boolean ehNumerica() {
        return tipo.ehNumerica();
    }

    public boolean ehCuringa() {
        return cor.ehCuringa();
    }

    public boolean podeSerJogadaSobre(UnoCard topo) {

        if (topo == null) return true;

        if (this.ehCuringa()) return true;

        if (topo.ehCuringa()) {
            return this.cor == topo.cor;
        }

        // msm cor
        if (this.cor == topo.cor) return true;

        // msm número
        if (this.ehNumerica() && topo.ehNumerica()) {
            return this.numero.equals(topo.numero);
        }

        // msm tipo especial
        if (!this.ehNumerica() && !topo.ehNumerica()) {
            return this.tipo == topo.tipo;
        }

        return false;
    }

    @Override
    public String toString() {
        if (ehNumerica()) {
            return cor.getNomeFormatado() + " " + numero;
        }
        return cor.getNomeFormatado() + " " + tipo.getNomeFormatado();
    }
}