package test;

import main.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FightManagerTest {

    // Cycle complet, comme dans le brief : Bjorn (FIRE) bat Sylve (NATURE) bat Lyra (ICE) bat Bjorn.
    private final Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15, Element.FIRE);
    private final Mage lyra = new Mage("Lyra", 90, 16, 20, 40, Element.ICE);
    private final Archer sylve = new Archer("Sylve", 95, 19, 23, 25, Element.NATURE);

    @Test
    void winnerIsFirstWhenMorePowerfulElementBonusIncluded() {
        // Bjorn (FIRE) bat Sylve (NATURE) : l'element de Bjorn a l'avantage.
        Ranking ranking = FightManager.fight1v1(bjorn, sylve);

        assertEquals(bjorn, ranking.getFighter());
        assertEquals(6, ranking.getPoints());
    }

    @Test
    void winnerIsSecondWhenMorePowerfulElementBonusIncluded() {
        // Lyra (ICE) bat Bjorn (FIRE) : l'element de Lyra a l'avantage.
        Ranking ranking = FightManager.fight1v1(bjorn, lyra);

        assertEquals(lyra, ranking.getFighter());
        assertEquals(7, ranking.getPoints());
    }

    @Test
    void sylveBeatsLyraThanksToElementAdvantage() {
        // Sylve (NATURE) bat Lyra (ICE) : l'element de Sylve a l'avantage.
        Ranking ranking = FightManager.fight1v1(lyra, sylve);

        assertEquals(sylve, ranking.getFighter());
        assertEquals(11, ranking.getPoints());
    }

    @Test
    void tieKeepsFirstWithZeroPoints() {
        Warrior bjornClone = new Warrior("BjornClone", 100, 22, 10, 15, Element.FIRE);

        Ranking ranking = FightManager.fight1v1(bjorn, bjornClone);

        assertEquals(bjorn, ranking.getFighter());
        assertEquals(0, ranking.getPoints());
    }

    @Test
    void contestRankingHasSameSizeAsFighterList() {
        List<Ranking> tournament = FightManager.fightContest(List.of(bjorn, lyra, sylve));

        assertEquals(3, tournament.size());
    }

    @Test
    void contestPointsAreCumulatedPerFighter() {
        List<Ranking> tournament = FightManager.fightContest(List.of(bjorn, lyra, sylve));

        assertEquals(6, pointsOf(tournament, bjorn));
        assertEquals(7, pointsOf(tournament, lyra));
        assertEquals(11, pointsOf(tournament, sylve));
    }

    @Test
    void contestIsSortedFromBestToWorst() {
        List<Ranking> tournament = FightManager.fightContest(List.of(bjorn, lyra, sylve));

        assertEquals(sylve, tournament.get(0).getFighter());
        assertEquals(lyra, tournament.get(1).getFighter());
        assertEquals(bjorn, tournament.get(2).getFighter());
    }

    @Test
    void streamVersionGivesTheSameResultAsTheLoopVersion() {
        List<Ranking> loopVersion = FightManager.fightContest(List.of(bjorn, lyra, sylve));
        List<Ranking> streamVersion = FightManager.fightContestUsingStreams(List.of(bjorn, lyra, sylve));

        assertEquals(loopVersion.size(), streamVersion.size());
        for (int i = 0; i < loopVersion.size(); i++) {
            assertEquals(loopVersion.get(i).getFighter(), streamVersion.get(i).getFighter());
            assertEquals(loopVersion.get(i).getPoints(), streamVersion.get(i).getPoints());
        }
    }

    private int pointsOf(List<Ranking> rankings, Fighter fighter) {
        for (Ranking ranking : rankings) {
            if (ranking.getFighter() == fighter) {
                return ranking.getPoints();
            }
        }
        throw new IllegalStateException("Combattant absent du classement : " + fighter.getName());
    }
}
