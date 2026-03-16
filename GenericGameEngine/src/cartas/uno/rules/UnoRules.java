package cartas.uno.rules;

import cartas.uno.engine.UnoGameEngine;
import cartas.uno.model.UnoCard;
import cartas.uno.model.TipoCartaUno;

public class UnoRules {

    public static boolean validarJogada(
            UnoCard cartaJogada,
            UnoCard cartaTopo,
            cartas.uno.model.CorUno corAtual
    ) {

        if (cartaJogada == null) return false;

        if (cartaJogada.ehCuringa()) return true;

        if (cartaJogada.getCor() == corAtual) return true;

        if (cartaJogada.ehNumerica() && cartaTopo.ehNumerica()) {
            return cartaJogada.getNumero().equals(cartaTopo.getNumero());
        }

        if (!cartaJogada.ehNumerica() && !cartaTopo.ehNumerica()) {
            return cartaJogada.getTipo() == cartaTopo.getTipo();
        }

        return false;
    }

    public static void aplicarEfeito(
            UnoCard cartaJogada,
            UnoGameEngine engine
    ) {

        TipoCartaUno tipo = cartaJogada.getTipo();

        switch (tipo) {

            case PULAR:
                engine.pularProximoJogador();
                break;

            case INVERTER:
                engine.inverterOrdem();
                break;

            case COMPRAR_DOIS:
                engine.forcarCompra(2);
                break;

            case CURINGA:
                // ele que escolhe
                break;

            case CURINGA_COMPRAR_QUATRO:
                engine.forcarCompra(4);
                break;

            default:
                // carta numérica n faz nada
                break;
        }
    }
}