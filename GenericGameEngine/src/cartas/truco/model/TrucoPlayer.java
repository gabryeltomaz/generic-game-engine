package cartas.truco.model;

import cartas.framework.model.Player;

public class TrucoPlayer extends Player {

    private final int duplaId;

    public TrucoPlayer(int id, int duplaId) {
        super(id);
        this.duplaId = duplaId;
    }

    public int getDuplaId() {
        return duplaId;
    }
}