package main;

/**
 * Classe utilitaire : ses methodes sont static car elles ne dependent d'aucun attribut,
 * elles se contentent de comparer ce qu'on leur donne. Elle n'a donc pas besoin d'etre creee.
 */
public class FightManager {

    private static final int ELEMENT_ADVANTAGE_BONUS = 8;

    public static Ranking fight1v1(Fighter first, Fighter second) {
        int firstPower = first.power();
        int secondPower = second.power();

        // L'avantage elementaire ne change pas la puissance des combattants, seulement la comparaison.
        if (first.getElement().beats(second.getElement())) {
            firstPower += ELEMENT_ADVANTAGE_BONUS;
        } else if (second.getElement().beats(first.getElement())) {
            secondPower += ELEMENT_ADVANTAGE_BONUS;
        }

        if (firstPower >= secondPower) {
            return new Ranking(first, firstPower - secondPower);
        }
        else {
            return new Ranking(second, secondPower - firstPower);
        }
    }
}
