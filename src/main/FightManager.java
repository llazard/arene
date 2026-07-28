package main;

/**
 * Classe utilitaire : ses methodes sont static car elles ne dependent d'aucun attribut,
 * elles se contentent de comparer ce qu'on leur donne. Elle n'a donc pas besoin d'etre creee.
 */
public class FightManager {

    public static Ranking fight1v1(Fighter first, Fighter second) {
        int firstPower = first.power();
        int secondPower = second.power();

        if (firstPower > secondPower) {
            return new Ranking(first, firstPower - secondPower);
        }
        if (secondPower > firstPower) {
            return new Ranking(second, secondPower - firstPower);
        }
        // Egalite parfaite : par convention, on retient le premier combattant, avec 0 point.
        return new Ranking(first, 0);
    }
}
