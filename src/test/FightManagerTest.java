package test;

import main.*;
import org.junit.jupiter.api.Test;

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
}
