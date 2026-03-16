package cartas.truco.model;

import cartas.framework.model.Deck;
import cartas.truco.config.TrucoConstants;

import java.util.Arrays;
import java.util.List;

public class TrucoDeck extends Deck {

    public TrucoDeck() {
        super();
        criarBaralhoTruco();
        embaralhar();
    }

    private void criarBaralhoTruco() {

        adicionarCartasRanqueadas(
                Arrays.asList(TrucoConstants.AS, TrucoConstants.DOIS, TrucoConstants.TRES),
                TrucoConstants.NAIPES
        );

        adicionarCarta(new TrucoCard(TrucoConstants.QUATRO, TrucoConstants.ESPADAS));
        adicionarCarta(new TrucoCard(TrucoConstants.QUATRO, TrucoConstants.PAUS));

        adicionarCartasRanqueadas(
                Arrays.asList(TrucoConstants.CINCO, TrucoConstants.SEIS),
                TrucoConstants.NAIPES
        );

        adicionarCarta(new TrucoCard(TrucoConstants.SETE, TrucoConstants.COPAS));
        adicionarCarta(new TrucoCard(TrucoConstants.SETE, TrucoConstants.OUROS));

        adicionarCartasRanqueadas(
                Arrays.asList(TrucoConstants.REI, TrucoConstants.DAMA, TrucoConstants.VALETE),
                TrucoConstants.NAIPES
        );
    }

    private void adicionarCartasRanqueadas(List<String> valores, List<String> naipes) {
        for (String valor : valores) {
            for (String naipe : naipes) {
                adicionarCarta(new TrucoCard(valor, naipe));
            }
        }
    }
}