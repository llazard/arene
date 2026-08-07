package main;

/**
 * Porte le resultat d'un affrontement : le combattant concerne, et les points qu'il a marques.
 */
public class Ranking {

    private final Fighter fighter;
    private final int points;

    public Ranking(Fighter fighter, int points) {
        this.fighter = fighter;
        this.points = points;
    }

    public Fighter getFighter() {
        return fighter;
    }

    public int getPoints() {
        return points;
    }

    public String getInformation() {
        return "Le vainqueur est : " + fighter.getName() +
                ", avec " + points +
                " point! ";
    }
}
