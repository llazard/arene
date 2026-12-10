package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    /**
     * Chaque combattant affronte tous les autres une fois. Version avec boucles.
     */
    public static List<Ranking> fightContest(List<Fighter> fighters) {
        List<Ranking> allDuels = duelsOf(fighters);

        // Regroupement : on additionne les points de chaque combattant, duel apres duel.
        Map<Fighter, Integer> totalPointsByFighter = new HashMap<>();
        for (Ranking duel : allDuels) {
            int currentPoints = totalPointsByFighter.getOrDefault(duel.getFighter(), 0);
            totalPointsByFighter.put(duel.getFighter(), currentPoints + duel.getPoints());
        }

        List<Ranking> finalRanking = new ArrayList<>();
        for (Map.Entry<Fighter, Integer> entry : totalPointsByFighter.entrySet()) {
            finalRanking.add(new Ranking(entry.getKey(), entry.getValue()));
        }

        // Tri par points decroissants, pour que le vainqueur du tournoi soit en tete de liste.
        finalRanking.sort((a, b) -> b.getPoints() - a.getPoints());
        return finalRanking;
    }

    /**
     * Meme resultat que fightContest, mais le regroupement et le tri sont ecrits avec des
     * streams, pour comparer les deux ecritures.
     */
    public static List<Ranking> fightContestUsingStreams(List<Fighter> fighters) {
        List<Ranking> allDuels = duelsOf(fighters);

        Map<Fighter, Integer> totalPointsByFighter = allDuels.stream()
                .collect(Collectors.groupingBy(Ranking::getFighter, Collectors.summingInt(Ranking::getPoints)));

        return totalPointsByFighter.entrySet().stream()
                .map(entry -> new Ranking(entry.getKey(), entry.getValue()))
                .sorted((a, b) -> b.getPoints() - a.getPoints())
                .collect(Collectors.toList());
    }

    // Double boucle commune aux deux versions : chaque combattant affronte chaque autre une seule fois.
    private static List<Ranking> duelsOf(List<Fighter> fighters) {
        List<Ranking> allDuels = new ArrayList<>();
        for (int i = 0; i < fighters.size(); i++) {
            for (int j = i + 1; j < fighters.size(); j++) {
                Fighter first = fighters.get(i);
                Fighter second = fighters.get(j);
                Ranking duel = fight1v1(first, second);
                Fighter loser = duel.getFighter() == first ? second : first;
                allDuels.add(duel);
                allDuels.add(new Ranking(loser, 0));
            }
        }
        return allDuels;
    }
}
