package test;

import main.Archer;
import main.FightManager;
import main.Mage;
import main.Ranking;
import main.Warrior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class FightManagerTest {

    private final Warrior bjorn = new Warrior("Bjorn", 100, 22, 10, 15);
    private final Mage lyra = new Mage("Lyra", 90, 16, 20, 40);
    private final Archer sylve = new Archer("Sylve", 95, 19, 23, 25);

    @Test
    void winnerIsFirstWhenMorePowerful() {
        Ranking ranking = FightManager.fight1v1(bjorn, lyra);

        assertSame(bjorn, ranking.getFighter());
        assertEquals(1, ranking.getPoints());
    }

    @Test
    void winnerIsSecondWhenMorePowerful() {
        Ranking ranking = FightManager.fight1v1(bjorn, sylve);

        assertSame(sylve, ranking.getFighter());
        assertEquals(2, ranking.getPoints());
    }

    @Test
    void tieKeepsFirstWithZeroPoints() {
        Warrior bjornClone = new Warrior("BjornClone", 100, 22, 10, 15);

        Ranking ranking = FightManager.fight1v1(bjorn, bjornClone);

        assertSame(bjorn, ranking.getFighter());
        assertEquals(0, ranking.getPoints());
    }
}
