package cartas.framework.model;

public class Player {

    private final int id;
    private final Hand hand;

    public Player(int id) {
        this.id = id;
        this.hand = new Hand();
    }

    public int getId() {
        return id;
    }

    public Hand getHand() {
        return hand;
    }
}